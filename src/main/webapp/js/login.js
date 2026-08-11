document.addEventListener("DOMContentLoaded", function() {


    const loginForm =
        document.getElementById("loginForm");


    if (loginForm) {


        loginForm.addEventListener(
            "submit",
            function(event) {


                const email =
                    document.getElementById("email").value.trim();


                const password =
                    document.getElementById("password").value.trim();




                // Email validation

                if (email === "") {


                    event.preventDefault();


                    alert(
                        "Please enter your email"
                    );


                    return;

                }



                const emailPattern =
                    /^[^\s@]+@[^\s@]+\.[^\s@]+$/;



                if (!emailPattern.test(email)) {


                    event.preventDefault();


                    alert(
                        "Please enter a valid email address"
                    );


                    return;

                }





                // Password validation

                if (password === "") {


                    event.preventDefault();


                    alert(
                        "Please enter your password"
                    );


                    return;

                }



                if (password.length < 6) {


                    event.preventDefault();


                    alert(
                        "Password must contain at least 6 characters"
                    );


                    return;

                }



            }
        );


    }



});