package id.ac.uii.tugasku.data

class TugasRepositoryMemori : TugasRepository {

    private val data = tugasAwal.toMutableList()
    private var idBaru = data.maxOf { it.id } + 1

    override fun ambilSemua(): List<Tugas> = data.toList()

    override fun tambah(
        judul: String,
        mataKuliah: String,
        tenggat: String
    ) {
        data.add(Tugas(idBaru++, judul, mataKuliah, tenggat))
    }

    override fun ubahStatus(id: Int) {
        val i = data.indexOfFirst { it.id == id }
        if (i < 0) return
        val t = data[i]
        data[i] = t.copy(selesai = !t.selesai)
    }

    override fun hapus(id: Int) {
        data.removeAll { it.id == id }
    }
}
