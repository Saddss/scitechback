# SciTech 用户管理 API 接口文档

## 接口概述
所有接口都使用 `@RequestBody` 方式接收参数，统一参数名为 `param`。

## 接口列表

### 1. 用户注册
- **接口地址**: `POST /user/register`
- **请求参数**: 
```json
{
  "username": "testuser",
  "password": "123456",
  "phone": "13800138000",
  "province": "北京市",
  "city": "北京市",
  "district": "朝阳区",
  "community": "某某社区",
  "residentialCommunity": "某某小区",
  "locationDetail": "详细地址",
  "sex": 1,
  "birthday": "1990-01-01"
}
```
- **响应数据**:
```json
{
  "code": "0",
  "message": null,
  "data": {
    "id": 1,
    "username": "testuser",
    "phone": "13800138000",
    "province": "北京市",
    "city": "北京市",
    "district": "朝阳区",
    "community": "某某社区",
    "residentialCommunity": "某某小区",
    "locationDetail": "详细地址",
    "avatarUrl": null,
    "expireDate": null,
    "activate": 1,
    "birthday": "1990-01-01T00:00:00",
    "sex": 1
  },
  "requestId": null
}
```

### 2. 用户登录
- **接口地址**: `POST /user/login`
- **请求参数**:
```json
{
  "username": "testuser",
  "password": "123456"
}
```
- **响应数据**:
```json
{
  "code": "0",
  "message": null,
  "data": {
    "id": 1,
    "username": "testuser",
    "phone": "13800138000",
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "expireTime": "24小时"
  },
  "requestId": null
}
```

### 3. 根据用户名查询用户
- **接口地址**: `POST /user/queryByUsername`
- **请求参数**:
```json
{
  "username": "testuser"
}
```
- **响应数据**: 同用户注册响应格式

### 4. 根据用户ID查询用户
- **接口地址**: `POST /user/queryById`
- **请求参数**:
```json
{
  "id": 1
}
```
- **响应数据**: 同用户注册响应格式

### 5. 更新用户信息
- **接口地址**: `POST /user/update`
- **请求参数**:
```json
{
  "id": 1,
  "phone": "13800138001",
  "province": "上海市",
  "city": "上海市",
  "district": "浦东新区",
  "community": "新社区",
  "residentialCommunity": "新小区",
  "locationDetail": "新详细地址",
  "avatarUrl": "http://example.com/avatar.jpg",
  "sex": 0,
  "birthday": "1995-05-05"
}
```
- **响应数据**: 同用户注册响应格式

### 6. 删除用户
- **接口地址**: `POST /user/delete`
- **请求参数**:
```json
{
  "id": 1
}
```
- **响应数据**:
```json
{
  "code": "0",
  "message": null,
  "data": null,
  "requestId": null
}
```

## 错误码说明
- `0`: 成功
- `A000001`: 用户端错误
- `A000111`: 用户名已存在
- `A000151`: 手机格式校验失败
- `A000120`: 密码校验失败
- `B000001`: 系统执行出错

## 注意事项
1. 所有接口都需要在请求头中携带 `Content-Type: application/json`
2. 除了登录接口外，其他接口都需要在请求头中携带有效的 `token`
3. 所有请求参数都通过 `@RequestBody` 方式传递
4. 参数验证失败会返回相应的错误信息
