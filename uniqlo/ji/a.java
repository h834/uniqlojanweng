package ji;

import java.util.Objects;

/* compiled from: ExpandedPair.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ii.b f18060a;

    /* renamed from: b, reason: collision with root package name */
    public final ii.b f18061b;

    /* renamed from: c, reason: collision with root package name */
    public final ii.c f18062c;

    public a(ii.b bVar, ii.b bVar2, ii.c cVar) {
        this.f18060a = bVar;
        this.f18061b = bVar2;
        this.f18062c = cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Objects.equals(this.f18060a, aVar.f18060a) || !Objects.equals(this.f18061b, aVar.f18061b) || !Objects.equals(this.f18062c, aVar.f18062c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (Objects.hashCode(this.f18060a) ^ Objects.hashCode(this.f18061b)) ^ Objects.hashCode(this.f18062c);
    }

    public final String toString() {
        Object valueOf;
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f18060a);
        sb2.append(" , ");
        sb2.append(this.f18061b);
        sb2.append(" : ");
        ii.c cVar = this.f18062c;
        if (cVar == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(cVar.f17009a);
        }
        sb2.append(valueOf);
        sb2.append(" ]");
        return sb2.toString();
    }
}
