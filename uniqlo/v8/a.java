package v8;

import com.facebook.stetho.websocket.CloseCodes;
import hr.f0;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: SearchDataManager.kt */
/* loaded from: classes.dex */
public interface a<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> {

    /* compiled from: SearchDataManager.kt */
    /* renamed from: v8.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0472a {
        public static /* synthetic */ wq.b a(a aVar, String str, Integer num, Integer num2, String str2, String str3, Boolean bool, Integer num3, String str4, Integer num4, Set set, Set set2, Set set3, Set set4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, String str6, boolean z10, String str7, String str8, String str9, int i10) {
            String str10;
            String str11 = (i10 & 8) != 0 ? null : str2;
            String str12 = (i10 & 16) != 0 ? null : str3;
            Boolean bool2 = (i10 & 32) != 0 ? null : bool;
            Integer num9 = (i10 & 64) != 0 ? null : num3;
            String str13 = (i10 & 128) != 0 ? null : str4;
            Integer num10 = (i10 & 256) != 0 ? null : num4;
            Set set5 = (i10 & 512) != 0 ? null : set;
            Set set6 = (i10 & 1024) != 0 ? null : set2;
            Set set7 = (i10 & 2048) != 0 ? null : set3;
            Set set8 = (i10 & 8192) != 0 ? null : set4;
            String str14 = (i10 & 16384) != 0 ? null : str5;
            Integer num11 = (32768 & i10) != 0 ? null : num5;
            Integer num12 = (65536 & i10) != 0 ? null : num6;
            Integer num13 = (131072 & i10) != 0 ? null : num7;
            Integer num14 = (262144 & i10) != 0 ? null : num8;
            String str15 = (524288 & i10) != 0 ? null : str6;
            boolean z11 = (2097152 & i10) != 0 ? false : z10;
            String str16 = (4194304 & i10) != 0 ? null : str7;
            String str17 = (8388608 & i10) != 0 ? null : str8;
            boolean z12 = (16777216 & i10) != 0;
            if ((i10 & 33554432) != 0) {
                w7.v.Companion.getClass();
                str10 = v.a.b();
            } else {
                str10 = str9;
            }
            return aVar.s0(str, num, num2, str11, str12, bool2, num9, str13, num10, set5, set6, set7, null, set8, str14, num11, num12, num13, num14, str15, null, z11, str16, str17, z12, str10);
        }

        public static /* synthetic */ wq.b c(a aVar, String str, String str2, String str3, b bVar, String str4, String str5, String str6, String str7, f fVar, String str8, Integer num, int i10, int i11, String str9, int i12) {
            String str10;
            String str11;
            b bVar2;
            String str12;
            String str13;
            String str14;
            String str15;
            f fVar2;
            String str16;
            Integer num2;
            boolean z10;
            if ((i12 & 2) != 0) {
                str10 = null;
            } else {
                str10 = str2;
            }
            if ((i12 & 4) != 0) {
                str11 = null;
            } else {
                str11 = str3;
            }
            if ((i12 & 8) != 0) {
                bVar2 = null;
            } else {
                bVar2 = bVar;
            }
            if ((i12 & 16) != 0) {
                str12 = null;
            } else {
                str12 = str4;
            }
            if ((i12 & 32) != 0) {
                str13 = null;
            } else {
                str13 = str5;
            }
            if ((i12 & 64) != 0) {
                str14 = null;
            } else {
                str14 = str6;
            }
            if ((i12 & 128) != 0) {
                str15 = null;
            } else {
                str15 = str7;
            }
            if ((i12 & 1024) != 0) {
                fVar2 = null;
            } else {
                fVar2 = fVar;
            }
            if ((i12 & 2048) != 0) {
                str16 = null;
            } else {
                str16 = str8;
            }
            if ((i12 & 16384) != 0) {
                num2 = null;
            } else {
                num2 = num;
            }
            if ((i12 & 2097152) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return aVar.A0(str, str10, str11, bVar2, str12, str13, str14, str15, null, null, fVar2, str16, null, false, num2, null, null, null, i10, i11, str9, z10);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchDataManager.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        @NotNull
        public static final C0473a Companion;
        public static final b KILOMETERS = new b("KILOMETERS", 0, "km");
        public static final b MILES = new b("MILES", 1, "mi");

        @NotNull
        private final String value;

        /* compiled from: SearchDataManager.kt */
        /* renamed from: v8.a$b$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0473a {
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{KILOMETERS, MILES};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0473a();
        }

        private b(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchDataManager.kt */
    /* loaded from: classes.dex */
    public static final class c {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;

        @NotNull
        public static final C0474a Companion;

        @NotNull
        private final String value;
        public static final c BABY = new c("BABY", 0, "10001");
        public static final c KIDS = new c("KIDS", 1, "10002");
        public static final c WOMEN = new c("WOMEN", 2, "10006");
        public static final c MEN = new c("MEN", 3, "10007");
        public static final c MATERNITY = new c("MATERNITY", 4, "10005");

        /* compiled from: SearchDataManager.kt */
        /* renamed from: v8.a$c$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0474a {
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{BABY, KIDS, WOMEN, MEN, MATERNITY};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0474a();
        }

        private c(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchDataManager.kt */
    /* loaded from: classes.dex */
    public static final class d {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d ASCENDING = new d("ASCENDING", 0, "+");
        public static final d DESCENDING = new d("DESCENDING", 1, "-");

        @NotNull
        private final String value;

        private static final /* synthetic */ d[] $values() {
            return new d[]{ASCENDING, DESCENDING};
        }

        static {
            d[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private d(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<d> getEntries() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchDataManager.kt */
    /* loaded from: classes.dex */
    public static final class e {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;

        @NotNull
        private final String value;
        public static final e STORE_NAME = new e("STORE_NAME", 0, "store_name");
        public static final e ADDRESS = new e("ADDRESS", 1, "address");
        public static final e LAT = new e("LAT", 2, "lat");
        public static final e LON = new e("LON", 3, "lon");

        private static final /* synthetic */ e[] $values() {
            return new e[]{STORE_NAME, ADDRESS, LAT, LON};
        }

        static {
            e[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private e(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchDataManager.kt */
    /* loaded from: classes.dex */
    public static final class f {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ f[] $VALUES;

        @NotNull
        public static final C0475a Companion;
        private final int value;
        public static final f NORMAL = new f("NORMAL", 0, CloseCodes.NORMAL_CLOSURE);
        public static final f LARGE_STORE = new f("LARGE_STORE", 1, 1001);
        public static final f FLAGSHIP_STORE = new f("FLAGSHIP_STORE", 2, 1005);

        /* compiled from: SearchDataManager.kt */
        /* renamed from: v8.a$f$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0475a {
        }

        private static final /* synthetic */ f[] $values() {
            return new f[]{NORMAL, LARGE_STORE, FLAGSHIP_STORE};
        }

        static {
            f[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0475a();
        }

        private f(String str, int i10, int i11) {
            this.value = i11;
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

        public final int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return String.valueOf(this.value);
        }
    }

    @NotNull
    wq.b A0(String str, String str2, String str3, b bVar, String str4, String str5, String str6, String str7, e eVar, d dVar, f fVar, String str8, String str9, boolean z10, Integer num, String str10, Boolean bool, Boolean bool2, int i10, int i11, String str11, boolean z11);

    @NotNull
    f0 B0(@NotNull String str);

    @NotNull
    wq.j<STORELIST> C0();

    @NotNull
    wq.b D0(@NotNull String str, String str2);

    @NotNull
    tr.a E0();

    @NotNull
    wq.j<PRODUCT> F0(@NotNull String str);

    @NotNull
    hr.a0 G0();

    @NotNull
    f0 H0(String str);

    @NotNull
    wq.b I0(int i10, @NotNull String str, String str2, boolean z10);

    @NotNull
    y8.a P();

    @NotNull
    wq.j<STORELIST> a();

    @NotNull
    wq.b o0(String str, String str2, @NotNull String str3);

    @NotNull
    wq.j<STORELIST> p0();

    @NotNull
    wq.b q0(@NotNull String str, String str2, String str3, b bVar, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Integer num, int i10);

    @NotNull
    wq.j<PRODUCT> r0(@NotNull String str, @NotNull String str2);

    @NotNull
    wq.b s0(@NotNull String str, Integer num, Integer num2, String str2, String str3, Boolean bool, Integer num3, String str4, Integer num4, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Set<String> set5, String str5, Integer num5, Integer num6, Integer num7, Integer num8, String str6, String str7, boolean z10, String str8, String str9, boolean z11, @NotNull String str10);

    @NotNull
    f0 t0(String str);

    @NotNull
    hr.a0 u0();

    @NotNull
    hr.a0 v0();

    void w0(@NotNull y8.a aVar);

    void x0();

    @NotNull
    wq.b y0(Boolean bool, Boolean bool2, b bVar, String str, String str2, String str3, String str4, int i10);

    @NotNull
    wq.b z0(@NotNull String str, @NotNull String str2);
}
