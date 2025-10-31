package ba;

/* compiled from: AutoValue_Event.java */
/* loaded from: classes.dex */
public final class a<T> extends d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f6671a = null;

    /* renamed from: b, reason: collision with root package name */
    public final T f6672b;

    /* renamed from: c, reason: collision with root package name */
    public final e f6673c;

    /* renamed from: d, reason: collision with root package name */
    public final f f6674d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Object obj, e eVar, b bVar) {
        if (obj != 0) {
            this.f6672b = obj;
            if (eVar != null) {
                this.f6673c = eVar;
                this.f6674d = bVar;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Override // ba.d
    public final Integer a() {
        return this.f6671a;
    }

    @Override // ba.d
    public final T c() {
        return this.f6672b;
    }

    @Override // ba.d
    public final e d() {
        return this.f6673c;
    }

    @Override // ba.d
    public final f e() {
        return this.f6674d;
    }

    public final boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Integer num = this.f6671a;
        if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
            if (this.f6672b.equals(dVar.c()) && this.f6673c.equals(dVar.d()) && ((fVar = this.f6674d) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                dVar.b();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.f6671a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode3 = (((((hashCode ^ 1000003) * 1000003) ^ this.f6672b.hashCode()) * 1000003) ^ this.f6673c.hashCode()) * 1000003;
        f fVar = this.f6674d;
        if (fVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar.hashCode();
        }
        return 0 ^ ((hashCode3 ^ hashCode2) * 1000003);
    }

    public final String toString() {
        return "Event{code=" + this.f6671a + ", payload=" + this.f6672b + ", priority=" + this.f6673c + ", productData=" + this.f6674d + ", eventContext=null}";
    }

    @Override // ba.d
    public final void b() {
    }
}
