const images=[

"https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg",

"https://images.pexels.com/photos/958545/pexels-photo-958545.jpeg",

"https://images.pexels.com/photos/70497/pexels-photo-70497.jpeg",

"https://images.pexels.com/photos/1640774/pexels-photo-1640774.jpeg"

];

let index=0;

const hero=document.getElementById("heroImage");

setInterval(()=>{

index=(index+1)%images.length;

hero.src=images[index];

},3000);