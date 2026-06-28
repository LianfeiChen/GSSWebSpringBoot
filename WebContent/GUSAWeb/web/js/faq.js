
$(document).ready( function(){

    // This looks at the initial state of each content area, and hide content areas that are closed
    $('.faq-content').each( function() {
        if( $(this).hasClass('faq-closed')) {
            $(this).hide();
        }
    });

    // This runs when a Toggle Title is clicked. It changes the CSS and then runs the animation
    $('.faq-title').each( function() {
        $(this).click(function() {
            var toggleContent = jQuery(this).next('.faq-content');

            $(this).toggleClass('faq-open').toggleClass('faq-closed');
            toggleContent.toggleClass('faq-open').toggleClass('faq-closed');
            toggleContent.slideToggle();
        });
    });

    $("#searchBox").on('keyup', function () {
        var matcher = new RegExp($(this).val(), 'gi');
        let tag;
        $('.faq-wrap').show().not(function () {
            tag = matcher.test($(this).find('.faq-content, .faq-title').text())
            return tag
        }).hide();

        $('.faq-term-title').show().not(function () {
            return tag
        }).hide();
    });
    

});
