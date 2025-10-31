package lg;

/* compiled from: MessagingClientEvent.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f22427p = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f22428a;

    /* renamed from: b, reason: collision with root package name */
    public final String f22429b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22430c;

    /* renamed from: d, reason: collision with root package name */
    public final b f22431d;

    /* renamed from: e, reason: collision with root package name */
    public final c f22432e;

    /* renamed from: f, reason: collision with root package name */
    public final String f22433f;

    /* renamed from: g, reason: collision with root package name */
    public final String f22434g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f22435i;

    /* renamed from: j, reason: collision with root package name */
    public final String f22436j;

    /* renamed from: l, reason: collision with root package name */
    public final EnumC0291a f22438l;

    /* renamed from: m, reason: collision with root package name */
    public final String f22439m;

    /* renamed from: o, reason: collision with root package name */
    public final String f22441o;

    /* renamed from: k, reason: collision with root package name */
    public final long f22437k = 0;

    /* renamed from: n, reason: collision with root package name */
    public final long f22440n = 0;

    /* compiled from: MessagingClientEvent.java */
    /* renamed from: lg.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0291a implements mf.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        EnumC0291a(int i10) {
            this.number_ = i10;
        }

        @Override // mf.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* compiled from: MessagingClientEvent.java */
    /* loaded from: classes2.dex */
    public enum b implements mf.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        b(int i10) {
            this.number_ = i10;
        }

        @Override // mf.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* compiled from: MessagingClientEvent.java */
    /* loaded from: classes2.dex */
    public enum c implements mf.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        c(int i10) {
            this.number_ = i10;
        }

        @Override // mf.c
        public int getNumber() {
            return this.number_;
        }
    }

    static {
        b bVar = b.UNKNOWN;
        c cVar = c.UNKNOWN_OS;
        EnumC0291a enumC0291a = EnumC0291a.UNKNOWN_EVENT;
    }

    public a(long j10, String str, String str2, b bVar, c cVar, String str3, String str4, int i10, int i11, String str5, EnumC0291a enumC0291a, String str6, String str7) {
        this.f22428a = j10;
        this.f22429b = str;
        this.f22430c = str2;
        this.f22431d = bVar;
        this.f22432e = cVar;
        this.f22433f = str3;
        this.f22434g = str4;
        this.h = i10;
        this.f22435i = i11;
        this.f22436j = str5;
        this.f22438l = enumC0291a;
        this.f22439m = str6;
        this.f22441o = str7;
    }
}
