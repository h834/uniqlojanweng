package wa;

import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.p000authapi.zbl;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public static final com.google.android.gms.common.api.a<C0494a> f34123a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final com.google.android.gms.common.api.a<GoogleSignInOptions> f34124b;

    /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
    @Deprecated
    /* renamed from: wa.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0494a implements a.d {

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public static final C0494a f34125c = new C0494a(new C0495a());

        /* renamed from: a, reason: collision with root package name */
        public final boolean f34126a;

        /* renamed from: b, reason: collision with root package name */
        public final String f34127b;

        /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
        @Deprecated
        /* renamed from: wa.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0495a {

            /* renamed from: a, reason: collision with root package name */
            @NonNull
            public final Boolean f34128a;

            /* renamed from: b, reason: collision with root package name */
            public String f34129b;

            public C0495a() {
                this.f34128a = Boolean.FALSE;
            }

            public C0495a(@NonNull C0494a c0494a) {
                this.f34128a = Boolean.FALSE;
                C0494a c0494a2 = C0494a.f34125c;
                c0494a.getClass();
                this.f34128a = Boolean.valueOf(c0494a.f34126a);
                this.f34129b = c0494a.f34127b;
            }
        }

        public C0494a(@NonNull C0495a c0495a) {
            this.f34126a = c0495a.f34128a.booleanValue();
            this.f34127b = c0495a.f34129b;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0494a)) {
                return false;
            }
            C0494a c0494a = (C0494a) obj;
            c0494a.getClass();
            if (p.a(null, null) && this.f34126a == c0494a.f34126a && p.a(this.f34127b, c0494a.f34127b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f34126a), this.f34127b});
        }
    }

    static {
        a.g gVar = new a.g();
        a.g gVar2 = new a.g();
        d dVar = new d();
        e eVar = new e();
        com.google.android.gms.common.api.a<c> aVar = b.f34130a;
        f34123a = new com.google.android.gms.common.api.a<>("Auth.CREDENTIALS_API", dVar, gVar);
        f34124b = new com.google.android.gms.common.api.a<>("Auth.GOOGLE_SIGN_IN_API", eVar, gVar2);
        new zbl();
    }
}
