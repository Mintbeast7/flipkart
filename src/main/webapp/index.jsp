<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Flipkart | Online Shopping</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, Helvetica, sans-serif;
        }

        body {
            height: 100vh;
            background: 
                linear-gradient(rgba(40,116,240,0.85), rgba(40,116,240,0.85)),
                url("https://images.unsplash.com/photo-1607082352121-fa243f3dde32");
            background-size: cover;
            background-position: center;
            display: flex;
            justify-content: center;
            align-items: center;
            color: white;
        }

        .container {
            text-align: center;
            max-width: 600px;
            padding: 40px;
        }

        h1 {
            font-size: 42px;
            margin-bottom: 10px;
        }

        h2 {
            font-size: 22px;
            font-weight: normal;
            margin-bottom: 25px;
        }

        p {
            font-size: 16px;
            line-height: 1.6;
            margin-bottom: 35px;
            opacity: 0.95;
        }

        a {
            text-decoration: none;
            background-color: #ffe500;
            color: #000;
            padding: 14px 36px;
            font-size: 18px;
            font-weight: bold;
            border-radius: 6px;
            transition: all 0.3s ease;
        }

        a:hover {
            background-color: #ffffff;
            color: #2874f0;
            transform: scale(1.05);
        }
    </style>
</head>

<body>
    <div class="container">
        <h1>Welcome to Flipkart</h1>
        <h2>India’s Biggest Online Store</h2>

        <p>
            Shop for mobiles, electronics, fashion, groceries, and more at unbeatable prices.
            Enjoy fast delivery, easy returns, and secure payments — all in one place.
        </p>

        <a href="viewProfile">Login to Continue</a>
    </div>
</body>
</html>
