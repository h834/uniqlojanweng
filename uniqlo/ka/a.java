package ka;

import java.util.Map;
import ka.d;

/* compiled from: AutoValue_SchedulerConfig.java */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final na.a f20745a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<ba.e, d.a> f20746b;

    public a(na.a aVar, Map<ba.e, d.a> map) {
        if (aVar != null) {
            this.f20745a = aVar;
            if (map != null) {
                this.f20746b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // ka.d
    public final na.a a() {
        return this.f20745a;
    }

    @Override // ka.d
    public final Map<ba.e, d.a> c() {
        return this.f20746b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f20745a.equals(dVar.a()) && this.f20746b.equals(dVar.c())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f20745a.hashCode() ^ 1000003) * 1000003) ^ this.f20746b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f20745a + ", values=" + this.f20746b + "}";
    }
}
