const services = [
  {id:'999', nameBn:'National Emergency Number', nameEn:'National Emergency', number:'999', category:'All'},
  {id:'109', nameBn:'Police Helpline Number', nameEn:'Police', number:'109', category:'Support'},
  {id:'106', nameBn:'Ambulance Service', nameEn:'Ambulance', number:'1994-999999', category:'Health'},
  {id:'16263', nameBn:'Women & Child Helpline', nameEn:'Women & Child Helpline', number:'109', category:'Help'},
  {id:'333', nameBn:'Electricity Helpline', nameEn:'Electricity Outage', number:'16216', category:'Electricity'},
  {id:'1098', nameBn:'Brac Helpline', nameEn:'Brac', number:'16445', category:'NGO'},
];

let heartCount = 0;
let coinCount = 100;
let copyCount = 0;

const heartEl = document.getElementById('heartCount');
const coinEl = document.getElementById('coinCount');
const copyEl = document.getElementById('copyCount');
const cardsContainer = document.getElementById('cardsContainer');
const historyList = document.getElementById('historyList');

function updateCounters(){
  heartEl.textContent = heartCount;
  coinEl.textContent = coinCount;
  copyEl.textContent = copyCount;
}

function addCard(service){
  const card = document.createElement('div');
  card.className = 'bg-white text-black p-4 rounded-lg flex flex-col justify-between shadow-lg hover:scale-105 transform transition';
  card.innerHTML = `
    <div class="flex items-center mb-2 gap-2">
      <div class="text-3xl cursor-pointer">💗</div>
      <div class="flex-1">
        <div class="font-bold text-lg">${service.nameBn}</div>
        <div class="text-sm text-gray">${service.nameEn}</div>
        <div class="text-sm mt-1"> ${service.number}</div>
        <div class="text-xs mt-1 bg-[#f5fff6] inline-block px-2 py-0.5 rounded">${service.category}</div>
      </div>
    </div>
    <div class="flex gap-2 mt-4">
      <button class="copyBtn flex-1 bg-white text-gray  py-2 rounded flex justify-center items-center gap-2 transition">📋 Copy</button>
      <button class="callBtn flex-1 bg-green-600 hover:bg-green-500 text-white py-2 rounded flex justify-center items-center gap-2 transition">📞 Call</button>
    </div>
  `;
  cardsContainer.appendChild(card);

  const heartIcon = card.querySelector('div.text-3xl');
  const copyBtn = card.querySelector('.copyBtn');
  const callBtn = card.querySelector('.callBtn');

  heartIcon.addEventListener('click', ()=>{
    heartCount++;
    updateCounters();
  });

  copyBtn.addEventListener('click', ()=>{
    navigator.clipboard.writeText(service.number);
    copyCount++;
    updateCounters();
    alert(`Copied ${service.nameEn}: ${service.number}`);
  });

  callBtn.addEventListener('click', ()=>{
    if(coinCount < 20){
      alert('Not enough coins! Need at least 20.');
      return;
    }
    coinCount -= 20;
    updateCounters();
    const li = document.createElement('li');
    li.textContent = `${service.nameBn} (${service.number}) — ${new Date().toLocaleString()}`;
    historyList.prepend(li);
    alert(`Calling ${service.nameEn}: ${service.number}`);
  });
}

services.forEach(addCard);

document.getElementById('clearHistory').addEventListener('click', ()=>{
  historyList.innerHTML = '';
});