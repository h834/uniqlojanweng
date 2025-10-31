package eg;

/* compiled from: Action.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f12911a;

    /* renamed from: b, reason: collision with root package name */
    public final d f12912b;

    /* compiled from: Action.java */
    /* renamed from: eg.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0177a {

        /* renamed from: a, reason: collision with root package name */
        public String f12913a;

        /* renamed from: b, reason: collision with root package name */
        public d f12914b;
    }

    public a(String str, d dVar) {
        this.f12911a = str;
        this.f12912b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (hashCode() != aVar.hashCode()) {
            return false;
        }
        String str = aVar.f12911a;
        String str2 = this.f12911a;
        if ((str2 == null && str != null) || (str2 != null && !str2.equals(str))) {
            return false;
        }
        d dVar = aVar.f12912b;
        d dVar2 = this.f12912b;
        if ((dVar2 == null && dVar == null) || (dVar2 != null && dVar2.equals(dVar))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        String str = this.f12911a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        d dVar = this.f12912b;
        if (dVar != null) {
            i11 = dVar.hashCode();
        }
        return i10 + i11;
    }
}
