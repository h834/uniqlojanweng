package t2;

import android.util.SparseArray;

/* compiled from: SpannedData.java */
/* loaded from: classes.dex */
public final class r<V> {

    /* renamed from: c, reason: collision with root package name */
    public final d2.e<V> f31461c;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray<V> f31460b = new SparseArray<>();

    /* renamed from: a, reason: collision with root package name */
    public int f31459a = -1;

    public r(a2.j jVar) {
        this.f31461c = jVar;
    }

    public final V a(int i10) {
        SparseArray<V> sparseArray;
        if (this.f31459a == -1) {
            this.f31459a = 0;
        }
        while (true) {
            int i11 = this.f31459a;
            sparseArray = this.f31460b;
            if (i11 <= 0 || i10 >= sparseArray.keyAt(i11)) {
                break;
            }
            this.f31459a--;
        }
        while (this.f31459a < sparseArray.size() - 1 && i10 >= sparseArray.keyAt(this.f31459a + 1)) {
            this.f31459a++;
        }
        return sparseArray.valueAt(this.f31459a);
    }
}
