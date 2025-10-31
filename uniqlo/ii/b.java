package ii;

/* compiled from: DataCharacter.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f17007a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17008b;

    public b(int i10, int i11) {
        this.f17007a = i10;
        this.f17008b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f17007a != bVar.f17007a || this.f17008b != bVar.f17008b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f17007a ^ this.f17008b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f17007a);
        sb2.append("(");
        return androidx.activity.b.g(sb2, this.f17008b, ')');
    }
}
