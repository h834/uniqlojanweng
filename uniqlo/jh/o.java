package jh;

/* compiled from: JsonObject.java */
/* loaded from: classes2.dex */
public final class o extends m {

    /* renamed from: a, reason: collision with root package name */
    public final lh.l<String, m> f18057a = new lh.l<>(false);

    public final boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof o) || !((o) obj).f18057a.equals(this.f18057a))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f18057a.hashCode();
    }
}
