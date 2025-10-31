package u5;

import java.util.Arrays;

/* compiled from: LottieResult.java */
/* loaded from: classes.dex */
public final class o<V> {

    /* renamed from: a, reason: collision with root package name */
    public final V f32152a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f32153b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(c cVar) {
        this.f32152a = cVar;
        this.f32153b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        V v4 = this.f32152a;
        if (v4 != null && v4.equals(oVar.f32152a)) {
            return true;
        }
        Throwable th2 = this.f32153b;
        if (th2 == null || oVar.f32153b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32152a, this.f32153b});
    }

    public o(Throwable th2) {
        this.f32153b = th2;
        this.f32152a = null;
    }
}
