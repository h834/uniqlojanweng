package lf;

import androidx.annotation.NonNull;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes2.dex */
public final class e implements kf.a<e> {

    /* renamed from: e, reason: collision with root package name */
    public static final lf.a f22413e = new lf.a(0);

    /* renamed from: f, reason: collision with root package name */
    public static final b f22414f = new jf.e() { // from class: lf.b
        @Override // jf.a
        public final void a(Object obj, jf.f fVar) {
            fVar.f((String) obj);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public static final c f22415g = new jf.e() { // from class: lf.c
        @Override // jf.a
        public final void a(Object obj, jf.f fVar) {
            fVar.g(((Boolean) obj).booleanValue());
        }
    };
    public static final a h = new a();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f22416a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f22417b;

    /* renamed from: c, reason: collision with root package name */
    public final lf.a f22418c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22419d;

    /* compiled from: JsonDataEncoderBuilder.java */
    /* loaded from: classes2.dex */
    public static final class a implements jf.e<Date> {

        /* renamed from: a, reason: collision with root package name */
        public static final SimpleDateFormat f22420a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f22420a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // jf.a
        public final void a(@NonNull Object obj, @NonNull jf.f fVar) {
            fVar.f(f22420a.format((Date) obj));
        }
    }

    public e() {
        HashMap hashMap = new HashMap();
        this.f22416a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f22417b = hashMap2;
        this.f22418c = f22413e;
        this.f22419d = false;
        hashMap2.put(String.class, f22414f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, f22415g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, h);
        hashMap.remove(Date.class);
    }

    @Override // kf.a
    @NonNull
    public final e a(@NonNull Class cls, @NonNull jf.c cVar) {
        this.f22416a.put(cls, cVar);
        this.f22417b.remove(cls);
        return this;
    }
}
