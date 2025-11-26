let students = [];
let student = {};

const findAllStudents = async() => {
    let body = document.getElementById('section');
    let content = '';
    
    await fetch(`${API_URL}/user`, {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
    }).then(response => response.json()).then(result => {
        const {data, error} = result;

        if(data.length !== 0){
            content = generateTable(data);
        }else{
            content = `   <div class="alert alert-secondary">
                    <span>De momento no hay registros</span>
                </div>`;
        }
        body.innerHTML = content;
    }).catch(console.log)
}

const generateTable = data => {
    let rows = '';
    data.forEach((item, index) => {
        rows += `
            <tr>
                <td>${index + 1}</td>
                <td>${item.student.fullName}</td>
                <td>${item.student.matricula}</td>
                <td>${item.email}</td>
                <td>
                    <button class="btn btn-danger"><i class="bi bi-trash"></i></button>
                    <button class="btn btn-primary"><i class="bi bi-pencil"></i></button>
                </td>
            </tr>
        `;
    });

    return `
        <div class="table-responsive">
            <table class="table table-hover table-striped">
                <thead>
                    <tr>
                        <th scope="col">#</th>
                        <th scope="col">Nombre completo</th>
                        <th scope="col">Matrícula</th>
                        <th scope="col">Correo</th>
                        <th scope="col">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    ${rows}
                </tbody>
            </table>
        </div>
    `;
};


(async() => {
    await findAllStudents();
})();