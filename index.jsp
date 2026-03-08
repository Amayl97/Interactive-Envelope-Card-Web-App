<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Share Love</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container">
        <div class="left"></div>
        <div class="mid">
            <h2>Generate card for your Loved ones</h2>
            <form method="post" action="createGreeting">
                <input type="text" name="sender" placeholder="Enter your name">
                <input type="text" name="receiver" placeholder="Enter receiver name">
                <textarea name="message" id="message" placeholder="Enter Message"></textarea>
                <button class="btn">Create Card</button>
            </form>
        </div>
        <div class="right"></div>
    </div>

    
</body>
</html>