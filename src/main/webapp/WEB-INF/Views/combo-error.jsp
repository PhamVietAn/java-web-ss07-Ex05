<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
  <meta charset="UTF-8">
  <title>Hệ thống gặp sự cố</title>
  <style>
    body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; }
    .error-container { border: 2px solid red; padding: 30px; display: inline-block; border-radius: 10px; background-color: #fff0f0;}
    h1 { color: #d32f2f; }
    a { text-decoration: none; padding: 10px 20px; background-color: #333; color: white; border-radius: 5px;}
    a:hover { background-color: #555; }
  </style>
</head>
<body>

<div class="error-container">
  <h1>Opps! Đã xảy ra lỗi hệ thống</h1>

  <p style="font-weight: bold;" th:text="${error}"></p>

  <br><br>
  <a th:href="@{/merchant/combo/add}">Quay lại trang tạo Combo</a>
</div>

</body>
</html>