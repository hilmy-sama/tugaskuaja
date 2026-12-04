package id.ac.uii.tugasku.data

interface TugasRepository {
    fun ambilSemua(): List<Tugas>
    fun tambah(judul: String, mataKuliah: String, tenggat: String)
    fun ubahStatus(id: Int)
    fun hapus(id: Int)
}
