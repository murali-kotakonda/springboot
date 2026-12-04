// Relative URL so it works under any context path (e.g. /productWeb when deployed as a WAR)
const API = 'api/products';
const headers = { 'Content-Type': 'application/json', 'Accept': 'application/json' };

const form = document.getElementById('productForm');
const rows = document.getElementById('rows');
const cancelBtn = document.getElementById('cancelBtn');

function field(id) { return document.getElementById(id); }

async function load() {
    const res = await fetch(API, { headers });
    const products = await res.json();
    rows.innerHTML = '';
    products.forEach(p => {
        const tr = document.createElement('tr');
        [p.id, p.name, p.price, p.quantity].forEach(v => {
            const td = document.createElement('td');
            td.textContent = v;   // textContent avoids HTML injection
            tr.appendChild(td);
        });
        const actions = document.createElement('td');
        const edit = document.createElement('button');
        edit.textContent = 'Edit';
        edit.onclick = () => startEdit(p);
        const del = document.createElement('button');
        del.textContent = 'Delete';
        del.onclick = () => remove(p.id);
        actions.append(edit, ' ', del);
        tr.appendChild(actions);
        rows.appendChild(tr);
    });
}

function startEdit(p) {
    field('id').value = p.id;
    field('name').value = p.name;
    field('price').value = p.price;
    field('quantity').value = p.quantity;
    field('saveBtn').textContent = 'Update';
    cancelBtn.hidden = false;
}

function reset() {
    form.reset();
    field('id').value = '';
    field('saveBtn').textContent = 'Add';
    cancelBtn.hidden = true;
}

async function remove(id) {
    await fetch(`${API}/${id}`, { method: 'DELETE' });
    load();
}

form.addEventListener('submit', async e => {
    e.preventDefault();
    const id = field('id').value;
    const body = JSON.stringify({
        name: field('name').value,
        price: parseFloat(field('price').value),
        quantity: parseInt(field('quantity').value, 10)
    });
    await fetch(id ? `${API}/${id}` : API, { method: id ? 'PUT' : 'POST', headers, body });
    reset();
    load();
});

cancelBtn.addEventListener('click', reset);

load();
