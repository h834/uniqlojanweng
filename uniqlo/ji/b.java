package ji;

import java.util.ArrayList;

/* compiled from: ExpandedRow.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f18063a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18064b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18065c = false;

    public b(int i10, ArrayList arrayList) {
        this.f18063a = new ArrayList(arrayList);
        this.f18064b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f18063a.equals(bVar.f18063a) || this.f18065c != bVar.f18065c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f18063a.hashCode() ^ Boolean.valueOf(this.f18065c).hashCode();
    }

    public final String toString() {
        return "{ " + this.f18063a + " }";
    }
}
