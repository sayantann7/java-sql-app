<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>User Dashboard</title>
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
      width: 380px;
      border-radius: 8px;
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
    }

    h2 {
      margin-top: 0;
      text-align: center;
      font-weight: 500;
      margin-bottom: 20px;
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

    .section {
      margin-top: 20px;
    }

    .btn {
      display: block;
      width: 100%;
      padding: 8px;
      margin-top: 8px;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      font-size: 14px;
    }

    .primary {
      background: #4a90e2;
      color: white;
    }

    .primary:hover {
      background: #357abd;
    }

    .danger {
      background: #e74c3c;
      color: white;
    }

    .danger:hover {
      background: #c0392b;
    }
  </style>
</head>
<body>

  <div class="card">
    <h2>Dashboard</h2>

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

    <div class="section">
      <div class="label">Journal Actions</div>

      <form action="createEntry.html" method="get">
        <button class="btn primary" type="submit">Create New Entry</button>
      </form>

      <form action="viewEntries" method="post">
        <button class="btn primary" type="submit">View My Entries</button>
      </form>

      <form action="searchEntry" method="get">
        <button class="btn primary" type="submit">Search Entry</button>
      </form>
    </div>

    <div class="section">
      <form action="logout" method="post">
        <button class="btn danger" type="submit">Logout</button>
      </form>
    </div>

  </div>

</body>
</html>