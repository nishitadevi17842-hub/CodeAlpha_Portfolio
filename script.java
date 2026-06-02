window.addEventListener("scroll",()=>{
    document.querySelectorAll("section").forEach(section=>{
        let position = section.getBoundingClientRect().top;
        if(position < window.innerHeight){
            section.style.opacity="1";
            section.style.transform="translateY(0)";
        }
    });
});