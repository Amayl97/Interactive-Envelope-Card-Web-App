
document.getElementById("copyBtn").addEventListener("click", function () {

    const link = document.getElementById("shareLink").value;

    navigator.clipboard.writeText(link).then(function () {
        const msg = document.getElementById("copyMessage");
		
        msg.classList.remove("hidden");


        setTimeout(() => {
            msg.classList.add("hidden");
        }, 2000);
    }).catch(function (err) {
        alert("Failed to copy link");
    });

});

