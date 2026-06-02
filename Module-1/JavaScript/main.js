console.log("Welcome to the Community Portal");

// Ex2
const portal="Community Portal",eventDate="2026-06-10";
let seats=5;seats--;console.log(`${portal} ${eventDate}`);

// Ex5
class Event{
constructor(name,cat,seats){
this.name=name;this.cat=cat;this.seats=seats;
}}
Event.prototype.checkAvailability=function(){
return this.seats>0;
};

// Ex6
let events=[
new Event("Music Night","Music",5),
new Event("Baking Workshop","Workshop",3),
new Event("Dance Show","Music",0)
];
events.push(new Event("Art Expo","Workshop",4));
console.log(events.filter(e=>e.cat=="Music"));
console.log(events.map(e=>"Event : "+e.name));

// Ex4 Closure
const regCount=(()=>{
let t=0;
return ()=>++t;
})();

// Ex7
const eventsDiv=document.querySelector("#events");

function show(list){
eventsDiv.innerHTML="";
list.forEach(e=>{
if(e.seats>0){
let d=document.createElement("div");
d.innerHTML=
`${e.name} (${e.cat}) Seats:${e.seats}
<button onclick="registerUser('${e.name}')">Register</button>`;
eventsDiv.appendChild(d);
}});
}

// Ex4 Functions
function addEvent(n,c,s){
events.push(new Event(n,c,s));
}
function filterEventsByCategory(cat,cb){
cb(cat=="All"?events:events.filter(e=>e.cat==cat));
}

// Ex3 + Ex11
function registerUser(name){
let n=document.querySelector('input[name="name"]').value;
let m=document.querySelector('input[name="email"]').value;

if(n==""||m==""){
msg.style.color="red";
msg.innerHTML="Fill Name & Email First";
return;
}

try{
let e=events.find(x=>x.name==name);
if(!e||e.seats<=0)throw "No Seats Available";
e.seats--;
msg.style.color="green";
msg.innerHTML=`Registered for ${name} | Total:${regCount()}`;
show(events);
}
catch(err){alert(err);}
}

// Ex8
category.onchange=()=>{
localStorage.setItem("event",category.value);
filterEventsByCategory(category.value,show);
};

search.addEventListener("keydown",()=>{
let t=search.value.toLowerCase();
show(events.filter(e=>e.name.toLowerCase().includes(t)));
});

// Ex10
const clone=[...events];
const {name:firstEvent}=clone[0];
console.log(firstEvent);

// Ex11 Form
regForm.addEventListener("submit",e=>{
e.preventDefault();
let {name,email}=regForm.elements;

if(name.value==""||email.value==""){
msg.innerHTML="Fill all fields";
return;
}

msg.innerHTML="Form Submitted";
sendData();
});

// Ex9
async function loadEvents(){
msg.innerHTML="Loading...";
await new Promise(r=>setTimeout(r,1000));
msg.innerHTML="Events Loaded";
}

// Ex12
function sendData(){
fetch("https://jsonplaceholder.typicode.com/posts",{
method:"POST",
body:JSON.stringify({user:"test"}),
headers:{"Content-Type":"application/json"}
})
.then(r=>r.json())
.then(()=>msg.innerHTML="Registration Sent")
.catch(()=>msg.innerHTML="Submission Failed");
}

// Ex13
console.log("Form Ready");
console.log(events);
console.log(Object.entries(events[0]));

// Ex14
$("#registerBtn").click(()=>$("#msg").fadeIn().fadeOut());
console.log("React/Vue improve component reuse");

// Ex1
window.onload=()=>{
alert("Portal Loaded");
let e=localStorage.getItem("event");
if(e)category.value=e;
show(events);
};