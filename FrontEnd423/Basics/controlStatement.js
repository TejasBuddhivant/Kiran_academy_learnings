var  a1=15;
// if(a1%2==0){
//     console.log("It is even number");
// }
// else{
//     console.log("It is odd number");
// }

if(a1%3==0 && a1%5==0){
    console.log("Mango and Apple");
}
else if(a1%3==0){
    console.log("Applw");
}
else if(a1%5==0){
    console.log("Mango");
}else{
    console.log("Not a mango and apple");
}


a2="banana";
switch(a2){
    case "apple":
        console.log("apple");
        break;
    case "mango":
        console.log("mango");
        break;
    case "banana":
        console.log("banana");
        break;

    default:
        console.log("Not a fruit");
}

for(i=1;i<=10;i++){
    console.log(i);
}
console.log("reverse printing")
i=10;
while(i>0){
    console.log(i);
    i--;
}

console.log("table printing");
i=1;
do
{
console.log("2 X ",i,2*i);
i++;
}while(i<=10)
