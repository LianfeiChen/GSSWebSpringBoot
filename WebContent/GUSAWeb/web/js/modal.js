jQuery(document).ready(function($) {

    var openModal = (function(){
	       var form = $(".modalOverlay");

            $(".openModal").on("click", function(e) {
            	e.preventDefault();
                form.fadeIn("slow");
                $("body").addClass("no-scroll");
            })

            // $(".closeModal").on("click", function(e) {
            // 	e.preventDefault();
            //     form.fadeOut("slow");
            //     $("body").removeClass("no-scroll");
            // })

            $(".btn_accept").on("click", function(e) {
                e.preventDefault();
                form.fadeOut("slow");
                $("body").removeClass("no-scroll");
            })

            form.on("click", function(e) {
                var clicked = $(e.target);

                if (clicked.is('.modalContent') || clicked.parents().is('.modalContent')) {
                    return;
                } else {
                    form.fadeOut("slow");
                    $("body").removeClass("no-scroll");
                }
            });
     })();

     var moreText = (function(){

        // Grabbing button & content id and assigning to a varaible.

        var button=$(".btn_showMore");
        var content=$(".termSection");
        //Connecting button variable to on click function
        button.click(function(e){
            e.preventDefault();
            content.addClass("open");
            button.addClass("btn-hide");
        });

     })();      
});

//# sourceMappingURL=modal.js.map
