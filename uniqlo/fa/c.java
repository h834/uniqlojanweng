package fa;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CreationContext.java */
/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13648a;

    /* renamed from: b, reason: collision with root package name */
    public final na.a f13649b;

    /* renamed from: c, reason: collision with root package name */
    public final na.a f13650c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13651d;

    public c(Context context, na.a aVar, na.a aVar2, String str) {
        if (context != null) {
            this.f13648a = context;
            if (aVar != null) {
                this.f13649b = aVar;
                if (aVar2 != null) {
                    this.f13650c = aVar2;
                    if (str != null) {
                        this.f13651d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // fa.h
    public final Context a() {
        return this.f13648a;
    }

    @Override // fa.h
    @NonNull
    public final String b() {
        return this.f13651d;
    }

    @Override // fa.h
    public final na.a c() {
        return this.f13650c;
    }

    @Override // fa.h
    public final na.a d() {
        return this.f13649b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f13648a.equals(hVar.a()) && this.f13649b.equals(hVar.d()) && this.f13650c.equals(hVar.c()) && this.f13651d.equals(hVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f13648a.hashCode() ^ 1000003) * 1000003) ^ this.f13649b.hashCode()) * 1000003) ^ this.f13650c.hashCode()) * 1000003) ^ this.f13651d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f13648a);
        sb2.append(", wallClock=");
        sb2.append(this.f13649b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f13650c);
        sb2.append(", backendName=");
        return a0.a.n(sb2, this.f13651d, "}");
    }
}
