document.addEventListener("DOMContentLoaded", function() {


    // Confirm delete action

    const deleteLinks =
        document.querySelectorAll(".delete-user");


    deleteLinks.forEach(function(link) {


        link.addEventListener("click", function(event) {


            const confirmDelete =
                confirm(
                    "Are you sure you want to delete this user?"
                );


            if (!confirmDelete) {

                event.preventDefault();

            }


        });


    });




    // Auto-hide messages after few seconds

    const messages =
        document.querySelectorAll(
            ".success, .error"
        );


    messages.forEach(function(message) {


        setTimeout(function() {

            message.style.display = "none";

        }, 4000);


    });





    // Search box validation

    const searchForm =
        document.querySelector(
            "#searchForm"
        );


    if (searchForm) {


        searchForm.addEventListener(
            "submit",
            function(event) {


                const keyword =
                    document.querySelector(
                        "#keyword"
                    ).value.trim();



                if (keyword.length === 0) {


                    event.preventDefault();


                    alert(
                        "Please enter search text"
                    );


                }


            }
        );

    }





    // Add user form validation

    const addUserForm =
        document.querySelector(
            "#addUserForm"
        );


    if (addUserForm) {


        addUserForm.addEventListener(
            "submit",
            function(event) {


                const password =
                    document.querySelector(
                        "#password"
                    ).value;



                if (password.length < 6) {


                    event.preventDefault();


                    alert(
                        "Password must contain at least 6 characters"
                    );


                }


            }
        );

    }



});