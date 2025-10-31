document.addEventListener('DOMContentLoaded', () => {
    const dataTableBody = document.getElementById('dataTableBody');
    const apiUrl = 'http://localhost:8080/api';

    async function fetchDataAndPopulateTable() {
        try {
            const response = await fetch(`${apiUrl}/autor`);
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const data = await response.json();

            dataTableBody.innerHTML = '';

            data.forEach(item => {
                const row = dataTableBody.insertRow();

                const idCell = row.insertCell();
                idCell.textContent = item.id;

                const nameCell = row.insertCell();
                nameCell.textContent = item.nome;

            });

        } catch (error) {
            console.error('Error fetching data:', error);
            dataTableBody.innerHTML = `<tr><td colspan="3" class="text-danger">Error loading data. Please try again later.</td></tr>`;
        }
    }

    fetchDataAndPopulateTable();
});