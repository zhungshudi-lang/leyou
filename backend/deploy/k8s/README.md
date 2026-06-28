# 乐优商城 Kubernetes 实战部署演示

这是一套教学版部署案例：把乐优商城拆成基础组件层和业务微服务层，部署到本地或测试 Kubernetes 集群。

## 1. 架构

基础组件：

- MySQL：业务库 `leyou`
- Redis：验证码、购物车、支付链接缓存
- RabbitMQ：商品变更、短信、页面静态化消息
- Nacos：服务注册发现
- Elasticsearch：商品搜索
- Seata：分布式事务协调

业务服务：

- `item-service` 商品服务
- `user-service` 用户服务
- `auth-service` 认证服务
- `cart-service` 购物车服务
- `order-service` 订单服务
- `search-service` 搜索服务
- `page-service` 页面静态化服务
- `api-gateway` 网关
- `leyou-portal` 商城前台静态站
- `leyou-images` 商品图片静态服务

## 2. 前置条件

本机需要有：

```bash
kubectl
docker
```

如果你用的是 Docker Desktop Kubernetes、minikube、kind 都可以。

确认集群可用：

```bash
kubectl get nodes
```

## 3. Maven 打包

在项目根目录执行：

```bash
mvn clean package -DskipTests
```

如果只想演示核心链路，可以先构建这些模块：

```bash
mvn -pl ly-item,ly-user,ly-auth,ly-cart,ly-order,ly-search,ly-page,ly-gateway -am package -DskipTests
```

## 4. 构建镜像

示例使用本地镜像名 `leyou/模块名:1.0.0`。

```bash
docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-item/target/ly-item-1.0-SNAPSHOT.jar \
  -t leyou/ly-item:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-user/target/ly-user-1.0-SNAPSHOT.jar \
  -t leyou/ly-user:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-auth/target/ly-auth-1.0-SNAPSHOT.jar \
  -t leyou/ly-auth:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-cart/target/ly-cart-1.0-SNAPSHOT.jar \
  -t leyou/ly-cart:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-order/target/ly-order-1.0-SNAPSHOT.jar \
  -t leyou/ly-order:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-search/target/ly-search-1.0-SNAPSHOT.jar \
  -t leyou/ly-search:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-page/target/ly-page-1.0-SNAPSHOT.jar \
  -t leyou/ly-page:1.0.0 .

docker build -f deploy/k8s/Dockerfile \
  --build-arg JAR_FILE=ly-gateway/target/ly-gateway-1.0-SNAPSHOT.jar \
  -t leyou/ly-gateway:1.0.0 .
```

本机是 Apple Silicon / arm64 时，课程用的 Nacos 官方旧镜像没有 arm64 manifest，本案例改为用课程资料里的 Nacos jar 构建本地镜像：

```bash
docker build -f deploy/k8s/nacos.Dockerfile \
  -t leyou/nacos:1.2.1 \
  "/Users/shudizhung/学习资料/乐优商城预习资料/day01、乐优电商-搭建环境/03.资料和工具/nacos"
```

如果使用 kind，需要把镜像加载进 kind：

```bash
kind load docker-image leyou/ly-item:1.0.0
kind load docker-image leyou/ly-user:1.0.0
kind load docker-image leyou/ly-auth:1.0.0
kind load docker-image leyou/ly-cart:1.0.0
kind load docker-image leyou/ly-order:1.0.0
kind load docker-image leyou/ly-search:1.0.0
kind load docker-image leyou/ly-page:1.0.0
kind load docker-image leyou/ly-gateway:1.0.0
```

## 5. 准备 RSA Secret

示例 YAML 里有占位 RSA 内容。真正部署时建议直接用文件创建 Secret：

```bash
kubectl create namespace leyou

kubectl -n leyou create secret generic leyou-secret \
  --from-literal=mysql-root-password=root \
  --from-literal=rabbitmq-username=leyou142 \
  --from-literal=rabbitmq-password=leyou \
  --from-file=rsa-key=.runtime/rsa-key/rsa-key \
  --from-file=rsa-key.pub=.runtime/rsa-key/rsa-key.pub \
  --dry-run=client -o yaml | kubectl apply -f -
```

然后再应用 ConfigMap：

```bash
kubectl apply -f deploy/k8s/00-namespace.yaml
kubectl apply -f deploy/k8s/01-config.yaml
```

如果你用上面的命令创建了真实 Secret，`01-config.yaml` 里的 Secret 会被覆盖为占位内容。简单做法是先执行 `01-config.yaml`，再执行上面的真实 Secret 命令。

## 6. 部署基础组件

```bash
kubectl apply -f deploy/k8s/02-infra.yaml
kubectl -n leyou get pods -w
```

等这些组件都进入 `Running`：

```text
mysql
redis
rabbitmq
nacos
elasticsearch
seata
```

说明：`02-infra.yaml` 使用 `mysql:8.0`。在 Apple Silicon / arm64 上，`mysql:5.7` 没有可用镜像；同时 MySQL 8 已加 `--default-authentication-plugin=mysql_native_password`，便于老版本 Java 驱动连接。

## 7. 导入数据库

先找到 MySQL Pod：

```bash
MYSQL_POD=$(kubectl -n leyou get pod -l app=mysql -o jsonpath='{.items[0].metadata.name}')
```

导入课程 SQL：

```bash
kubectl -n leyou cp "/Users/shudizhung/学习资料/乐优商城预习资料/day01、乐优电商-搭建环境/03.资料和工具/sql脚本/leyou.sql" "$MYSQL_POD:/tmp/leyou.sql"

kubectl -n leyou exec -it "$MYSQL_POD" -- \
  mysql -uroot -proot --default-character-set=utf8 leyou -e "source /tmp/leyou.sql"
```

给 Seata 添加 `undo_log`：

```bash
kubectl -n leyou exec -it "$MYSQL_POD" -- mysql -uroot -proot leyou -e "
CREATE TABLE IF NOT EXISTS undo_log (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  branch_id bigint(20) NOT NULL,
  xid varchar(100) NOT NULL,
  context varchar(128) NOT NULL,
  rollback_info longblob NOT NULL,
  log_status int(11) NOT NULL,
  log_created datetime NOT NULL,
  log_modified datetime NOT NULL,
  ext varchar(100) DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY ux_undo_log (xid,branch_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;"
```

## 8. 部署业务服务

```bash
kubectl apply -f deploy/k8s/03-apps.yaml
kubectl -n leyou get pods -w
```

建议启动顺序理解为：

```text
item-service
user-service
auth-service
search-service/page-service
cart-service/order-service
api-gateway
```

K8s 会同时拉起，实际排查时按这个顺序看日志。

## 9. 部署前端

前台项目是传统静态页面，使用 Nginx 托管，并由 Nginx 把 `/api` 代理到 K8s 内部的 `api-gateway:10010`。

构建前端镜像：

```bash
docker build -f deploy/k8s/portal.Dockerfile \
  -t leyou/portal:1.0.0 \
  "/Users/shudizhung/学习资料/乐优商城预习资料/day18、分布式锁/01.代码/leyou-portal"
```

部署前端：

```bash
kubectl apply -f deploy/k8s/04-portal.yaml
```

访问前台：

```text
http://127.0.0.1:30080
```

前端入口代理后端接口的验证地址：

```text
http://127.0.0.1:30080/api/item/category/list?ids=1
```

## 10. 部署商品图片

商品 SKU 图片来自课程资料：

```text
/Users/shudizhung/学习资料/乐优商城预习资料/day07、构建商品索引库【Elasticsearch】/03.资料和工具/sku图片/images
```

构建图片服务镜像：

```bash
docker build -f deploy/k8s/images.Dockerfile \
  -t leyou/images:1.0.0 \
  "/Users/shudizhung/学习资料/乐优商城预习资料/day07、构建商品索引库【Elasticsearch】/03.资料和工具/sku图片"
```

部署图片服务：

```bash
kubectl apply -f deploy/k8s/05-images.yaml
```

把数据库里的图片域名改成本地图片服务：

```bash
kubectl -n leyou exec deploy/mysql -- mysql -uroot -proot --default-character-set=utf8 leyou -e "
UPDATE tb_sku
SET images = REPLACE(images, 'http://image.leyou.com', 'http://127.0.0.1:30081')
WHERE images LIKE 'http://image.leyou.com%';"
```

验证图片：

```text
http://127.0.0.1:30081/images/12/15/1524297315534.jpg
```

## 11. 验证

查看服务：

```bash
kubectl -n leyou get svc
kubectl -n leyou get pods
```

查看 Nacos 注册情况：

```bash
kubectl -n leyou port-forward svc/nacos 8848:8848
```

浏览器打开：

```text
http://127.0.0.1:8848/nacos
```

默认账号：

```text
nacos / nacos
```

访问网关：

```bash
kubectl -n leyou port-forward svc/api-gateway 10010:10010
```

然后访问：

```text
http://127.0.0.1:10010
```

如果你用 NodePort，也可以访问：

```text
http://127.0.0.1:30010
```

一个可以验证网关、商品服务、MySQL 链路的接口：

```text
http://127.0.0.1:30010/api/item/category/list?ids=1
```

## 12. 常用排错命令

查看某个服务日志：

```bash
kubectl -n leyou logs deploy/item-service
kubectl -n leyou logs deploy/order-service
kubectl -n leyou logs deploy/api-gateway
kubectl -n leyou logs deploy/leyou-portal
kubectl -n leyou logs deploy/leyou-images
```

进入 Pod：

```bash
kubectl -n leyou exec -it deploy/item-service -- sh
```

确认服务注册：

```bash
kubectl -n leyou logs deploy/nacos
kubectl -n leyou logs deploy/seata
```

删除全部演示资源：

```bash
kubectl delete namespace leyou
```

## 11. 生产化注意点

这套 YAML 是演示版，不是生产版。生产要补：

- MySQL、Redis、Elasticsearch 使用 StatefulSet + PVC
- Nacos、RabbitMQ、Seata 做高可用
- Secret 不要提交到 Git
- 镜像推送到 Harbor/Docker Registry
- 使用 Ingress 暴露网关
- 使用 readiness/liveness probes
- 使用 ConfigMap 管理各服务环境配置
- 日志接入 EFK/Loki
- 资源 requests/limits 按压测结果设置
