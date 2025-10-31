package l6;

import androidx.annotation.NonNull;
import java.io.InputStream;
import l6.e;
import u6.t;

/* compiled from: InputStreamRewinder.java */
/* loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final t f22215a;

    /* compiled from: InputStreamRewinder.java */
    /* loaded from: classes.dex */
    public static final class a implements e.a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final o6.b f22216a;

        public a(o6.b bVar) {
            this.f22216a = bVar;
        }

        @Override // l6.e.a
        @NonNull
        public final Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // l6.e.a
        @NonNull
        public final e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f22216a);
        }
    }

    public k(InputStream inputStream, o6.b bVar) {
        t tVar = new t(inputStream, bVar);
        this.f22215a = tVar;
        tVar.mark(5242880);
    }

    @Override // l6.e
    @NonNull
    public final InputStream a() {
        t tVar = this.f22215a;
        tVar.reset();
        return tVar;
    }

    @Override // l6.e
    public final void b() {
        this.f22215a.h();
    }
}
