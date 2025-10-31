package gk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Failure.kt */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Throwable f14842a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f14843b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f14844c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0<Unit> f14845d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final c f14846e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final int value;
        public static final a DEFAULT = new a("DEFAULT", 0, 0);
        public static final a LINKAGE = new a("LINKAGE", 1, 1);
        public static final a SCAN = new a("SCAN", 2, 2);
        public static final a SCAN_QR = new a("SCAN_QR", 3, 3);
        public static final a OFFLINE = new a("OFFLINE", 4, 4);
        public static final a BASKET = new a("BASKET", 5, 5);
        public static final a BASKET_EXCEED_LIMIT = new a("BASKET_EXCEED_LIMIT", 6, 6);
        public static final a INVENTORY = new a("INVENTORY", 7, 7);
        public static final a LOCATION = new a("LOCATION", 8, 8);
        public static final a GPS = new a("GPS", 9, 9);
        public static final a BACK_IN_STOCK = new a("BACK_IN_STOCK", 10, 10);
        public static final a EC_TOKEN_EXPIRED = new a("EC_TOKEN_EXPIRED", 11, 11);
        public static final a ACCESS_RESTRICTION = new a("ACCESS_RESTRICTION", 12, 12);
        public static final a ACCESS_RESTRICTION_WITH_NON_CACHE = new a("ACCESS_RESTRICTION_WITH_NON_CACHE", 13, 13);
        public static final a ACCESS_RESTRICTION_WITH_ADD_TO_BASKET = new a("ACCESS_RESTRICTION_WITH_ADD_TO_BASKET", 14, 16);
        public static final a DUPLICATE_SCAN = new a("DUPLICATE_SCAN", 15, 17);
        public static final a OVER_MAX_SCAN = new a("OVER_MAX_SCAN", 16, 18);
        public static final a NOTIFICATION_SETTING_UPDATE = new a("NOTIFICATION_SETTING_UPDATE", 17, 19);
        public static final a NOTIFICATION_SETTING_GET = new a("NOTIFICATION_SETTING_GET", 18, 20);
        public static final a DUPLICATE_SUBMISSION_ERROR = new a("DUPLICATE_SUBMISSION_ERROR", 19, 21);
        public static final a ALTERATION_DISABLED = new a("ALTERATION_DISABLED", 20, 22);
        public static final a MUST_BE_QUEUED = new a("MUST_BE_QUEUED", 21, 23);
        public static final a LIVE_STATION = new a("LIVE_STATION", 22, 24);

        private static final /* synthetic */ a[] $values() {
            return new a[]{DEFAULT, LINKAGE, SCAN, SCAN_QR, OFFLINE, BASKET, BASKET_EXCEED_LIMIT, INVENTORY, LOCATION, GPS, BACK_IN_STOCK, EC_TOKEN_EXPIRED, ACCESS_RESTRICTION, ACCESS_RESTRICTION_WITH_NON_CACHE, ACCESS_RESTRICTION_WITH_ADD_TO_BASKET, DUPLICATE_SCAN, OVER_MAX_SCAN, NOTIFICATION_SETTING_UPDATE, NOTIFICATION_SETTING_GET, DUPLICATE_SUBMISSION_ERROR, ALTERATION_DISABLED, MUST_BE_QUEUED, LIVE_STATION};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10, int i11) {
            this.value = i11;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static abstract class b {

        /* compiled from: Failure.kt */
        /* loaded from: classes2.dex */
        public static final class a extends b {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f14847a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final String f14848b;

            public a(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.f14847a = code;
                this.f14848b = "OS";
            }

            @Override // gk.o.b
            @NotNull
            public final String a() {
                return this.f14847a;
            }

            @Override // gk.o.b
            @NotNull
            public final String b() {
                return this.f14848b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && Intrinsics.a(this.f14847a, ((a) obj).f14847a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14847a.hashCode();
            }

            @NotNull
            public final String toString() {
                return a0.a.n(new StringBuilder("App(code="), this.f14847a, ")");
            }
        }

        /* compiled from: Failure.kt */
        /* renamed from: gk.o$b$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0201b extends b {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f14849a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final String f14850b;

            public C0201b(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.f14849a = code;
                this.f14850b = "BFF";
            }

            @Override // gk.o.b
            @NotNull
            public final String a() {
                return this.f14849a;
            }

            @Override // gk.o.b
            @NotNull
            public final String b() {
                return this.f14850b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0201b) && Intrinsics.a(this.f14849a, ((C0201b) obj).f14849a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14849a.hashCode();
            }

            @NotNull
            public final String toString() {
                return a0.a.n(new StringBuilder("Bff(code="), this.f14849a, ")");
            }
        }

        /* compiled from: Failure.kt */
        /* loaded from: classes2.dex */
        public static final class c extends b {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f14851a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final String f14852b;

            public c(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.f14851a = code;
                this.f14852b = "QUEUE-IT";
            }

            @Override // gk.o.b
            @NotNull
            public final String a() {
                return this.f14851a;
            }

            @Override // gk.o.b
            @NotNull
            public final String b() {
                return this.f14852b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Intrinsics.a(this.f14851a, ((c) obj).f14851a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14851a.hashCode();
            }

            @NotNull
            public final String toString() {
                return a0.a.n(new StringBuilder("QueueIt(code="), this.f14851a, ")");
            }
        }

        /* compiled from: Failure.kt */
        /* loaded from: classes2.dex */
        public static final class d extends b {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f14853a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final String f14854b;

            public d(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.f14853a = code;
                this.f14854b = "SPA";
            }

            @Override // gk.o.b
            @NotNull
            public final String a() {
                return this.f14853a;
            }

            @Override // gk.o.b
            @NotNull
            public final String b() {
                return this.f14854b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && Intrinsics.a(this.f14853a, ((d) obj).f14853a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14853a.hashCode();
            }

            @NotNull
            public final String toString() {
                return a0.a.n(new StringBuilder("Spa(code="), this.f14853a, ")");
            }
        }

        @NotNull
        public abstract String a();

        @NotNull
        public abstract String b();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class c {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c UNDEFINED = new c("UNDEFINED", 0);
        public static final c RETRY = new c("RETRY", 1);
        public static final c LOGOUT = new c("LOGOUT", 2);
        public static final c RE_LOGIN = new c("RE_LOGIN", 3);

        private static final /* synthetic */ c[] $values() {
            return new c[]{UNDEFINED, RETRY, LOGOUT, RE_LOGIN};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private c(String str, int i10) {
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
    }

    public o(@NotNull Throwable throwable, @NotNull b origin, @NotNull a failureType, Function0<Unit> function0, @NotNull c resolutionType) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(failureType, "failureType");
        Intrinsics.checkNotNullParameter(resolutionType, "resolutionType");
        this.f14842a = throwable;
        this.f14843b = origin;
        this.f14844c = failureType;
        this.f14845d = function0;
        this.f14846e = resolutionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Intrinsics.a(this.f14842a, oVar.f14842a) && Intrinsics.a(this.f14843b, oVar.f14843b) && this.f14844c == oVar.f14844c && Intrinsics.a(this.f14845d, oVar.f14845d) && this.f14846e == oVar.f14846e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f14844c.hashCode() + ((this.f14843b.hashCode() + (this.f14842a.hashCode() * 31)) * 31)) * 31;
        Function0<Unit> function0 = this.f14845d;
        if (function0 == null) {
            hashCode = 0;
        } else {
            hashCode = function0.hashCode();
        }
        return this.f14846e.hashCode() + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        return "Failure(throwable=" + this.f14842a + ", origin=" + this.f14843b + ", failureType=" + this.f14844c + ", resolution=" + this.f14845d + ", resolutionType=" + this.f14846e + ")";
    }

    public /* synthetic */ o(Throwable th2, b bVar, a aVar, Function0 function0, c cVar, int i10) {
        this(th2, (i10 & 2) != 0 ? p.a(th2) : bVar, (i10 & 4) != 0 ? a.DEFAULT : aVar, (i10 & 8) != 0 ? null : function0, (i10 & 16) != 0 ? c.UNDEFINED : cVar);
    }
}
