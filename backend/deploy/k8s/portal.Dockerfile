FROM nginx:alpine

COPY . /usr/share/nginx/html

RUN find /usr/share/nginx/html -type f \( -name "*.html" -o -name "*.js" \) \
    -exec sed -i \
    -e 's#http://api\.leyou\.com/api#/api#g' \
    -e 's#http://www\.leyou\.com#http://127.0.0.1:30080#g' \
    -e 's#domain:"leyou\.com"#domain:window.location.hostname#g' \
    {} +
