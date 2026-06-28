jQuery(document).ready(function($) {
                //owl carousel
      $("#owl-demo").owlCarousel({
            autoplay:true,
            autoplayTimeout:6000,
            loop:true,
            items : 1,
      });
            $('#owl-demo2').owlCarousel({
            autoplay:true,
            margin:20,
				    nav:true,
					  autoplayTimeout:5000,
            loop:true,
				    responsive:{
				        0:{
				            items:1
				        },
				        480:{
				            items:2
				        },
				        700:{
				            items:4
				        },
				        1000:{
				            items:3
				        },
				        1100:{
				            items:5
				        }
				      }
				})
  });
