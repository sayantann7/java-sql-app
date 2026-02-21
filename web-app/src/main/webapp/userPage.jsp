<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>User Info</title>
  <style>
    body {
      margin: 0;
      font-family: Arial, sans-serif;
      background: #f4f6f8;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }

    .card {
      background: #ffffff;
      padding: 25px 30px;
      width: 350px;
      border-radius: 8px;
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
    }

    h2 {
      margin-top: 0;
      margin-bottom: 20px;
      font-weight: 500;
      text-align: center;
    }

    .info {
      margin-bottom: 12px;
    }

    .label {
      font-size: 12px;
      color: #666;
    }

    .value {
      font-size: 15px;
      font-weight: 500;
    }
  </style>
</head>
<body>

  <div class="card">
    <h2>User Details</h2>

    <div class="info">
      <div class="label">User ID</div>
      <div class="value">${userid}</div>
    </div>

    <div class="info">
      <div class="label">Name</div>
      <div class="value">${name}</div>
    </div>

    <div class="info">
      <div class="label">Email</div>
      <div class="value">${email}</div>
    </div>

  </div>

</body>
</html>