package k7;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.p;

/* compiled from: Endpoint.kt */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f20610a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f20611b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final f f20612c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Endpoint.kt */
    /* loaded from: classes.dex */
    public static final class f {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ f[] $VALUES;
        public static final f V1 = new f("V1", 0, "v1");
        public static final f V2 = new f("V2", 1, "v2");

        @NotNull
        private final String version;

        private static final /* synthetic */ f[] $values() {
            return new f[]{V1, V2};
        }

        static {
            f[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private f(String str, int i10, String str2) {
            this.version = str2;
        }

        @NotNull
        public static fs.a<f> getEntries() {
            return $ENTRIES;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }
    }

    public b(String str, String str2, f fVar) {
        this.f20610a = str;
        this.f20611b = str2;
        this.f20612c = fVar;
    }

    @NotNull
    public abstract String a();

    @NotNull
    public abstract void b();

    @NotNull
    public abstract String c();

    @NotNull
    public abstract String d();

    @NotNull
    public abstract List<String> e();

    @NotNull
    public abstract void f();

    @NotNull
    public abstract String g();

    @NotNull
    public final String h() {
        if (Intrinsics.a(this.f20610a, "uq") && Intrinsics.a(this.f20611b, "jp")) {
            f();
            return "https://qa.res-x.com";
        }
        f();
        return "https://www.res-x.com";
    }

    @NotNull
    public abstract String i(boolean z10);

    /* compiled from: Endpoint.kt */
    /* loaded from: classes.dex */
    public static final class a extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String brand, @NotNull String region, @NotNull f version) {
            super(brand, region, version);
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(version, "version");
        }

        @Override // k7.b
        @NotNull
        public final String a() {
            return "http://10.0.2.2:3333/native_app/" + this.f20612c.getVersion() + '/';
        }

        @Override // k7.b
        @NotNull
        public final String c() {
            return h();
        }

        @Override // k7.b
        @NotNull
        public final String d() {
            return "https://".concat(i(false));
        }

        @Override // k7.b
        @NotNull
        public final List<String> e() {
            if (Intrinsics.a(this.f20611b, "ca")) {
                return p.e("https://prodtest-queue-ca.uniqlo.com/", "https://fastretailing.queue-it.net/");
            }
            return p.e("https://prodtest-queue-ap.uniqlo.com/", "https://fastretailing.queue-it.net/");
        }

        @Override // k7.b
        @NotNull
        public final String g() {
            return "https://" + i(false) + '/';
        }

        @Override // k7.b
        @NotNull
        public final String i(boolean z10) {
            if (Intrinsics.a(this.f20610a, "uq")) {
                return "prodtest.uniqlo.com";
            }
            return "prodtest.plst.com";
        }

        @Override // k7.b
        @NotNull
        public final void b() {
        }

        @Override // k7.b
        @NotNull
        public final void f() {
        }
    }

    /* compiled from: Endpoint.kt */
    /* renamed from: k7.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0270b extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0270b(@NotNull String brand, @NotNull String region, @NotNull f version) {
            super(brand, region, version);
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(version, "version");
        }

        @Override // k7.b
        @NotNull
        public final String a() {
            return "https://api.fastretailing.com/native_app/" + this.f20612c.getVersion() + '/';
        }

        @Override // k7.b
        @NotNull
        public final String c() {
            return "https://www.res-x.com";
        }

        @Override // k7.b
        @NotNull
        public final String d() {
            return "https://".concat(i(false));
        }

        @Override // k7.b
        @NotNull
        public final List<String> e() {
            if (Intrinsics.a(this.f20611b, "ca")) {
                return p.e("https://queue-ca.uniqlo.com/", "https://frus.queue-it.net/");
            }
            return p.e("https://queue-ap.uniqlo.com/", "https://frap.queue-it.net/");
        }

        @Override // k7.b
        @NotNull
        public final String g() {
            return "https://" + i(false) + '/';
        }

        @Override // k7.b
        @NotNull
        public final String i(boolean z10) {
            if (Intrinsics.a(this.f20610a, "uq")) {
                return "www.uniqlo.com";
            }
            return "www.plst.com";
        }

        @Override // k7.b
        @NotNull
        public final void b() {
        }

        @Override // k7.b
        @NotNull
        public final void f() {
        }
    }

    /* compiled from: Endpoint.kt */
    /* loaded from: classes.dex */
    public static final class c extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String brand, @NotNull String region, @NotNull f version) {
            super(brand, region, version);
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(version, "version");
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
        
            if (r1.equals("ca") == false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        
            if (r1.equals("us") == false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
        
            r1 = "canary-native-app.us-east-1.ec.uniqlo.com";
         */
        @Override // k7.b
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String a() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            String str2 = this.f20611b;
            int hashCode = str2.hashCode();
            if (hashCode != 3166) {
                if (hashCode != 3576) {
                    if (hashCode == 3742) {
                    }
                } else if (str2.equals("ph")) {
                    str = "canary-native-app.ap-southeast-1.ec.uniqlo.com";
                }
                str = "canary-native-app.ap-northeast-1.ec.uniqlo.com";
            }
            sb2.append("https://".concat(str));
            sb2.append("/native_app/");
            sb2.append(this.f20612c.getVersion());
            sb2.append('/');
            return sb2.toString();
        }

        @Override // k7.b
        @NotNull
        public final String c() {
            return "https://www.res-x.com";
        }

        @Override // k7.b
        @NotNull
        public final String d() {
            return "https://".concat(i(false));
        }

        @Override // k7.b
        @NotNull
        public final List<String> e() {
            if (Intrinsics.a(this.f20611b, "ca")) {
                return p.e("https://queue-ca.uniqlo.com/", "https://frus.queue-it.net/");
            }
            return p.e("https://queue-ap.uniqlo.com/", "https://frap.queue-it.net/");
        }

        @Override // k7.b
        @NotNull
        public final String g() {
            return "https://" + i(false) + '/';
        }

        @Override // k7.b
        @NotNull
        public final String i(boolean z10) {
            if (Intrinsics.a(this.f20610a, "uq")) {
                return "www.uniqlo.com";
            }
            return "www.plst.com";
        }

        @Override // k7.b
        @NotNull
        public final void b() {
        }

        @Override // k7.b
        @NotNull
        public final void f() {
        }
    }

    /* compiled from: Endpoint.kt */
    /* loaded from: classes.dex */
    public static final class d extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String brand, @NotNull String region, @NotNull f version) {
            super(brand, region, version);
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(version, "version");
        }

        @Override // k7.b
        @NotNull
        public final String a() {
            return "https://stage-api.fastretailing.com/native_app/" + this.f20612c.getVersion() + '/';
        }

        @Override // k7.b
        @NotNull
        public final String c() {
            return h();
        }

        @Override // k7.b
        @NotNull
        public final String d() {
            return "https://".concat(i(false));
        }

        @Override // k7.b
        @NotNull
        public final List<String> e() {
            if (Intrinsics.a(this.f20611b, "ca")) {
                return p.e("https://prodtest-queue-ca.uniqlo.com/", "https://fastretailing.queue-it.net/");
            }
            return p.e("https://prodtest-queue-ap.uniqlo.com/", "https://fastretailing.queue-it.net/");
        }

        @Override // k7.b
        @NotNull
        public final String g() {
            return "https://" + i(false) + '/';
        }

        @Override // k7.b
        @NotNull
        public final String i(boolean z10) {
            if (Intrinsics.a(this.f20610a, "uq")) {
                if (z10) {
                    return "www.uniqlo.com";
                }
                return "prodtest.uniqlo.com";
            }
            return "prodtest.plst.com";
        }

        @Override // k7.b
        @NotNull
        public final void b() {
        }

        @Override // k7.b
        @NotNull
        public final void f() {
        }
    }

    /* compiled from: Endpoint.kt */
    /* loaded from: classes.dex */
    public static final class e extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String brand, @NotNull String region, @NotNull f version) {
            super(brand, region, version);
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(version, "version");
        }

        @Override // k7.b
        @NotNull
        public final String a() {
            return "https://canary-native-app.ap-northeast-1.ec.fastretailing.io/native_app/" + this.f20612c.getVersion() + '/';
        }

        @Override // k7.b
        @NotNull
        public final String c() {
            return h();
        }

        @Override // k7.b
        @NotNull
        public final String d() {
            return "https://".concat(i(false));
        }

        @Override // k7.b
        @NotNull
        public final List<String> e() {
            if (Intrinsics.a(this.f20611b, "ca")) {
                return p.e("https://prodtest-queue-ca.uniqlo.com/", "https://fastretailing.queue-it.net/");
            }
            return p.e("https://prodtest-queue-ap.uniqlo.com/", "https://fastretailing.queue-it.net/");
        }

        @Override // k7.b
        @NotNull
        public final String g() {
            return "https://" + i(false) + '/';
        }

        @Override // k7.b
        @NotNull
        public final String i(boolean z10) {
            if (Intrinsics.a(this.f20610a, "uq")) {
                return "prodtest.uniqlo.com";
            }
            return "prodtest.plst.com";
        }

        @Override // k7.b
        @NotNull
        public final void b() {
        }

        @Override // k7.b
        @NotNull
        public final void f() {
        }
    }
}
