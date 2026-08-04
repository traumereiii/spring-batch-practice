### 실행 (현재 위치에서)
```
pwd => {proejctHome}/docker/mysql
docker-compose up -d
```

### 덤프 파일로부터 데이터 복원하기

```
mysql -P 13312 -u root -p safed < {덤프파일}.sql
```
