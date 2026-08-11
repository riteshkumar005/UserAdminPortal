document.addEventListener("DOMContentLoaded", function() {


    const registerForm =
        document.getElementById("registerForm");


    if (registerForm) {


        registerForm.addEventListener(
            "submit",
            function(event) {


                const firstName =
                    document.getElementById("firstName")
                        .value.trim();


                const lastName =
                    document.getElementById("lastName")
                        .value.trim();


                const email =
                    document.getElementById("email")
                        .value.trim();


                const password =
                    document.getElementById("password")
                        .value.trim();





                // First name validation

                if (firstName === "") {


                    event.preventDefault();


                    alert(
                        "Please enter first name"
                    );


                    return;

                }





                // Last name validation

                if (lastName === "") {


                    event.preventDefault();


                    alert(
                        "Please enter last name"
                    );


                    return;

                }





                // Email validation

                const emailPattern =
                    /^[^\s@]+@[^\s@]+\.[^\s@]+$/;



                if (!emailPattern.test(email)) {


                    event.preventDefault();


                    alert(
                        "Please enter a valid email"
                    );


                    return;

                }





                // Password validation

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