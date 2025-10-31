package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import lh.l;

/* loaded from: classes2.dex */
public final class TypeAdapters {
    public static final jh.x A;
    public static final jh.x B;

    /* renamed from: a, reason: collision with root package name */
    public static final jh.x f10240a = new AnonymousClass31(Class.class, new jh.v(new k()));

    /* renamed from: b, reason: collision with root package name */
    public static final jh.x f10241b = new AnonymousClass31(BitSet.class, new jh.v(new u()));

    /* renamed from: c, reason: collision with root package name */
    public static final x f10242c;

    /* renamed from: d, reason: collision with root package name */
    public static final jh.x f10243d;

    /* renamed from: e, reason: collision with root package name */
    public static final jh.x f10244e;

    /* renamed from: f, reason: collision with root package name */
    public static final jh.x f10245f;

    /* renamed from: g, reason: collision with root package name */
    public static final jh.x f10246g;
    public static final jh.x h;

    /* renamed from: i, reason: collision with root package name */
    public static final jh.x f10247i;

    /* renamed from: j, reason: collision with root package name */
    public static final jh.x f10248j;

    /* renamed from: k, reason: collision with root package name */
    public static final b f10249k;

    /* renamed from: l, reason: collision with root package name */
    public static final jh.x f10250l;

    /* renamed from: m, reason: collision with root package name */
    public static final g f10251m;

    /* renamed from: n, reason: collision with root package name */
    public static final h f10252n;

    /* renamed from: o, reason: collision with root package name */
    public static final i f10253o;

    /* renamed from: p, reason: collision with root package name */
    public static final jh.x f10254p;

    /* renamed from: q, reason: collision with root package name */
    public static final jh.x f10255q;

    /* renamed from: r, reason: collision with root package name */
    public static final jh.x f10256r;

    /* renamed from: s, reason: collision with root package name */
    public static final jh.x f10257s;

    /* renamed from: t, reason: collision with root package name */
    public static final jh.x f10258t;
    public static final jh.x u;

    /* renamed from: v, reason: collision with root package name */
    public static final jh.x f10259v;

    /* renamed from: w, reason: collision with root package name */
    public static final jh.x f10260w;

    /* renamed from: x, reason: collision with root package name */
    public static final jh.x f10261x;

    /* renamed from: y, reason: collision with root package name */
    public static final jh.x f10262y;

    /* renamed from: z, reason: collision with root package name */
    public static final t f10263z;

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$30, reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass30 implements jh.x {
        @Override // jh.x
        public final <T> jh.w<T> b(jh.h hVar, oh.a<T> aVar) {
            aVar.equals(null);
            return null;
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$31, reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass31 implements jh.x {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f10264a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ jh.w f10265b;

        public AnonymousClass31(Class cls, jh.w wVar) {
            this.f10264a = cls;
            this.f10265b = wVar;
        }

        @Override // jh.x
        public final <T> jh.w<T> b(jh.h hVar, oh.a<T> aVar) {
            if (aVar.getRawType() == this.f10264a) {
                return this.f10265b;
            }
            return null;
        }

        public final String toString() {
            return "Factory[type=" + this.f10264a.getName() + ",adapter=" + this.f10265b + "]";
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$32, reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass32 implements jh.x {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f10266a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Class f10267b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ jh.w f10268c;

        public AnonymousClass32(Class cls, Class cls2, jh.w wVar) {
            this.f10266a = cls;
            this.f10267b = cls2;
            this.f10268c = wVar;
        }

        @Override // jh.x
        public final <T> jh.w<T> b(jh.h hVar, oh.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType != this.f10266a && rawType != this.f10267b) {
                return null;
            }
            return this.f10268c;
        }

        public final String toString() {
            return "Factory[type=" + this.f10267b.getName() + "+" + this.f10266a.getName() + ",adapter=" + this.f10268c + "]";
        }
    }

    /* loaded from: classes2.dex */
    public class a extends jh.w<AtomicIntegerArray> {
        @Override // jh.w
        public final AtomicIntegerArray a(ph.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.s0()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.G0()));
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException(e10);
                }
            }
            aVar.d0();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // jh.w
        public final void b(ph.c cVar, AtomicIntegerArray atomicIntegerArray) {
            cVar.h();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.u0(r6.get(i10));
            }
            cVar.d0();
        }
    }

    /* loaded from: classes2.dex */
    public class a0 extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.G0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            if (number == null) {
                cVar.m0();
            } else {
                cVar.u0(r4.intValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            try {
                return Long.valueOf(aVar.H0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            Number number2 = number;
            if (number2 == null) {
                cVar.m0();
            } else {
                cVar.u0(number2.longValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b0 extends jh.w<AtomicInteger> {
        @Override // jh.w
        public final AtomicInteger a(ph.a aVar) {
            try {
                return new AtomicInteger(aVar.G0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, AtomicInteger atomicInteger) {
            cVar.u0(atomicInteger.get());
        }
    }

    /* loaded from: classes2.dex */
    public class c extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return Float.valueOf((float) aVar.B0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            Number number2 = number;
            if (number2 == null) {
                cVar.m0();
                return;
            }
            if (!(number2 instanceof Float)) {
                number2 = Float.valueOf(number2.floatValue());
            }
            cVar.B0(number2);
        }
    }

    /* loaded from: classes2.dex */
    public class c0 extends jh.w<AtomicBoolean> {
        @Override // jh.w
        public final AtomicBoolean a(ph.a aVar) {
            return new AtomicBoolean(aVar.y0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, AtomicBoolean atomicBoolean) {
            cVar.H0(atomicBoolean.get());
        }
    }

    /* loaded from: classes2.dex */
    public class d extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return Double.valueOf(aVar.B0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            Number number2 = number;
            if (number2 == null) {
                cVar.m0();
            } else {
                cVar.t0(number2.doubleValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d0<T extends Enum<T>> extends jh.w<T> {

        /* renamed from: a, reason: collision with root package name */
        public final HashMap f10276a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        public final HashMap f10277b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        public final HashMap f10278c = new HashMap();

        /* loaded from: classes2.dex */
        public class a implements PrivilegedAction<Field[]> {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Class f10279a;

            public a(Class cls) {
                this.f10279a = cls;
            }

            @Override // java.security.PrivilegedAction
            public final Field[] run() {
                Field[] declaredFields = this.f10279a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public d0(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String name = r42.name();
                    String str = r42.toString();
                    kh.b bVar = (kh.b) field.getAnnotation(kh.b.class);
                    if (bVar != null) {
                        name = bVar.value();
                        for (String str2 : bVar.alternate()) {
                            this.f10276a.put(str2, r42);
                        }
                    }
                    this.f10276a.put(name, r42);
                    this.f10277b.put(str, r42);
                    this.f10278c.put(r42, name);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // jh.w
        public final Object a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            Enum r02 = (Enum) this.f10276a.get(M0);
            if (r02 == null) {
                return (Enum) this.f10277b.get(M0);
            }
            return r02;
        }

        @Override // jh.w
        public final void b(ph.c cVar, Object obj) {
            String str;
            Enum r32 = (Enum) obj;
            if (r32 == null) {
                str = null;
            } else {
                str = (String) this.f10278c.get(r32);
            }
            cVar.G0(str);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends jh.w<Character> {
        @Override // jh.w
        public final Character a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            if (M0.length() == 1) {
                return Character.valueOf(M0.charAt(0));
            }
            StringBuilder o10 = a0.f.o("Expecting character, got: ", M0, "; at ");
            o10.append(aVar.n0());
            throw new JsonSyntaxException(o10.toString());
        }

        @Override // jh.w
        public final void b(ph.c cVar, Character ch2) {
            String valueOf;
            Character ch3 = ch2;
            if (ch3 == null) {
                valueOf = null;
            } else {
                valueOf = String.valueOf(ch3);
            }
            cVar.G0(valueOf);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends jh.w<String> {
        @Override // jh.w
        public final String a(ph.a aVar) {
            ph.b O0 = aVar.O0();
            if (O0 == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            if (O0 == ph.b.BOOLEAN) {
                return Boolean.toString(aVar.y0());
            }
            return aVar.M0();
        }

        @Override // jh.w
        public final void b(ph.c cVar, String str) {
            cVar.G0(str);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends jh.w<BigDecimal> {
        @Override // jh.w
        public final BigDecimal a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            try {
                return new BigDecimal(M0);
            } catch (NumberFormatException e10) {
                StringBuilder o10 = a0.f.o("Failed parsing '", M0, "' as BigDecimal; at path ");
                o10.append(aVar.n0());
                throw new JsonSyntaxException(o10.toString(), e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, BigDecimal bigDecimal) {
            cVar.B0(bigDecimal);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends jh.w<BigInteger> {
        @Override // jh.w
        public final BigInteger a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            try {
                return new BigInteger(M0);
            } catch (NumberFormatException e10) {
                StringBuilder o10 = a0.f.o("Failed parsing '", M0, "' as BigInteger; at path ");
                o10.append(aVar.n0());
                throw new JsonSyntaxException(o10.toString(), e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, BigInteger bigInteger) {
            cVar.B0(bigInteger);
        }
    }

    /* loaded from: classes2.dex */
    public class i extends jh.w<lh.k> {
        @Override // jh.w
        public final lh.k a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return new lh.k(aVar.M0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, lh.k kVar) {
            cVar.B0(kVar);
        }
    }

    /* loaded from: classes2.dex */
    public class j extends jh.w<StringBuilder> {
        @Override // jh.w
        public final StringBuilder a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return new StringBuilder(aVar.M0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, StringBuilder sb2) {
            String sb3;
            StringBuilder sb4 = sb2;
            if (sb4 == null) {
                sb3 = null;
            } else {
                sb3 = sb4.toString();
            }
            cVar.G0(sb3);
        }
    }

    /* loaded from: classes2.dex */
    public class k extends jh.w<Class> {
        @Override // jh.w
        public final Class a(ph.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // jh.w
        public final void b(ph.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* loaded from: classes2.dex */
    public class l extends jh.w<StringBuffer> {
        @Override // jh.w
        public final StringBuffer a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return new StringBuffer(aVar.M0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, StringBuffer stringBuffer) {
            String stringBuffer2;
            StringBuffer stringBuffer3 = stringBuffer;
            if (stringBuffer3 == null) {
                stringBuffer2 = null;
            } else {
                stringBuffer2 = stringBuffer3.toString();
            }
            cVar.G0(stringBuffer2);
        }
    }

    /* loaded from: classes2.dex */
    public class m extends jh.w<URL> {
        @Override // jh.w
        public final URL a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            if ("null".equals(M0)) {
                return null;
            }
            return new URL(M0);
        }

        @Override // jh.w
        public final void b(ph.c cVar, URL url) {
            String externalForm;
            URL url2 = url;
            if (url2 == null) {
                externalForm = null;
            } else {
                externalForm = url2.toExternalForm();
            }
            cVar.G0(externalForm);
        }
    }

    /* loaded from: classes2.dex */
    public class n extends jh.w<URI> {
        @Override // jh.w
        public final URI a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
            } else {
                try {
                    String M0 = aVar.M0();
                    if (!"null".equals(M0)) {
                        return new URI(M0);
                    }
                } catch (URISyntaxException e10) {
                    throw new JsonIOException(e10);
                }
            }
            return null;
        }

        @Override // jh.w
        public final void b(ph.c cVar, URI uri) {
            String aSCIIString;
            URI uri2 = uri;
            if (uri2 == null) {
                aSCIIString = null;
            } else {
                aSCIIString = uri2.toASCIIString();
            }
            cVar.G0(aSCIIString);
        }
    }

    /* loaded from: classes2.dex */
    public class o extends jh.w<InetAddress> {
        @Override // jh.w
        public final InetAddress a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return InetAddress.getByName(aVar.M0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, InetAddress inetAddress) {
            String hostAddress;
            InetAddress inetAddress2 = inetAddress;
            if (inetAddress2 == null) {
                hostAddress = null;
            } else {
                hostAddress = inetAddress2.getHostAddress();
            }
            cVar.G0(hostAddress);
        }
    }

    /* loaded from: classes2.dex */
    public class p extends jh.w<UUID> {
        @Override // jh.w
        public final UUID a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            String M0 = aVar.M0();
            try {
                return UUID.fromString(M0);
            } catch (IllegalArgumentException e10) {
                StringBuilder o10 = a0.f.o("Failed parsing '", M0, "' as UUID; at path ");
                o10.append(aVar.n0());
                throw new JsonSyntaxException(o10.toString(), e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, UUID uuid) {
            String uuid2;
            UUID uuid3 = uuid;
            if (uuid3 == null) {
                uuid2 = null;
            } else {
                uuid2 = uuid3.toString();
            }
            cVar.G0(uuid2);
        }
    }

    /* loaded from: classes2.dex */
    public class q extends jh.w<Currency> {
        @Override // jh.w
        public final Currency a(ph.a aVar) {
            String M0 = aVar.M0();
            try {
                return Currency.getInstance(M0);
            } catch (IllegalArgumentException e10) {
                StringBuilder o10 = a0.f.o("Failed parsing '", M0, "' as Currency; at path ");
                o10.append(aVar.n0());
                throw new JsonSyntaxException(o10.toString(), e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, Currency currency) {
            cVar.G0(currency.getCurrencyCode());
        }
    }

    /* loaded from: classes2.dex */
    public class r extends jh.w<Calendar> {
        @Override // jh.w
        public final Calendar a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            aVar.h();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (aVar.O0() != ph.b.END_OBJECT) {
                String I0 = aVar.I0();
                int G0 = aVar.G0();
                if ("year".equals(I0)) {
                    i10 = G0;
                } else if ("month".equals(I0)) {
                    i11 = G0;
                } else if ("dayOfMonth".equals(I0)) {
                    i12 = G0;
                } else if ("hourOfDay".equals(I0)) {
                    i13 = G0;
                } else if ("minute".equals(I0)) {
                    i14 = G0;
                } else if ("second".equals(I0)) {
                    i15 = G0;
                }
            }
            aVar.e0();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // jh.w
        public final void b(ph.c cVar, Calendar calendar) {
            if (calendar == null) {
                cVar.m0();
                return;
            }
            cVar.C();
            cVar.h0("year");
            cVar.u0(r4.get(1));
            cVar.h0("month");
            cVar.u0(r4.get(2));
            cVar.h0("dayOfMonth");
            cVar.u0(r4.get(5));
            cVar.h0("hourOfDay");
            cVar.u0(r4.get(11));
            cVar.h0("minute");
            cVar.u0(r4.get(12));
            cVar.h0("second");
            cVar.u0(r4.get(13));
            cVar.e0();
        }
    }

    /* loaded from: classes2.dex */
    public class s extends jh.w<Locale> {
        @Override // jh.w
        public final Locale a(ph.a aVar) {
            String str;
            String str2;
            String str3 = null;
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.M0(), "_");
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str2 = stringTokenizer.nextToken();
            } else {
                str2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str3 = stringTokenizer.nextToken();
            }
            if (str2 == null && str3 == null) {
                return new Locale(str);
            }
            if (str3 == null) {
                return new Locale(str, str2);
            }
            return new Locale(str, str2, str3);
        }

        @Override // jh.w
        public final void b(ph.c cVar, Locale locale) {
            String locale2;
            Locale locale3 = locale;
            if (locale3 == null) {
                locale2 = null;
            } else {
                locale2 = locale3.toString();
            }
            cVar.G0(locale2);
        }
    }

    /* loaded from: classes2.dex */
    public class t extends jh.w<jh.m> {
        public static jh.m c(ph.a aVar, ph.b bVar) {
            int i10 = v.f10280a[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6) {
                            aVar.K0();
                            return jh.n.f18056a;
                        }
                        throw new IllegalStateException("Unexpected token: " + bVar);
                    }
                    return new jh.p(Boolean.valueOf(aVar.y0()));
                }
                return new jh.p(aVar.M0());
            }
            return new jh.p(new lh.k(aVar.M0()));
        }

        public static jh.m d(ph.a aVar, ph.b bVar) {
            int i10 = v.f10280a[bVar.ordinal()];
            if (i10 != 4) {
                if (i10 != 5) {
                    return null;
                }
                aVar.h();
                return new jh.o();
            }
            aVar.a();
            return new jh.j();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void e(jh.m mVar, ph.c cVar) {
            boolean z10;
            if (mVar != null && !(mVar instanceof jh.n)) {
                boolean z11 = mVar instanceof jh.p;
                if (z11) {
                    if (z11) {
                        jh.p pVar = (jh.p) mVar;
                        Serializable serializable = pVar.f18058a;
                        if (serializable instanceof Number) {
                            cVar.B0(pVar.j());
                            return;
                        } else if (serializable instanceof Boolean) {
                            cVar.H0(pVar.i());
                            return;
                        } else {
                            cVar.G0(pVar.h());
                            return;
                        }
                    }
                    throw new IllegalStateException("Not a JSON Primitive: " + mVar);
                }
                boolean z12 = mVar instanceof jh.j;
                if (z12) {
                    cVar.h();
                    if (z12) {
                        Iterator<jh.m> it = ((jh.j) mVar).iterator();
                        while (it.hasNext()) {
                            e(it.next(), cVar);
                        }
                        cVar.d0();
                        return;
                    }
                    throw new IllegalStateException("Not a JSON Array: " + mVar);
                }
                if (mVar instanceof jh.o) {
                    cVar.C();
                    lh.l lVar = lh.l.this;
                    l.e eVar = lVar.f22472f.f22484d;
                    int i10 = lVar.f22471e;
                    while (true) {
                        l.e eVar2 = lVar.f22472f;
                        if (eVar != eVar2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            if (eVar != eVar2) {
                                if (lVar.f22471e == i10) {
                                    l.e eVar3 = eVar.f22484d;
                                    cVar.h0((String) eVar.f22486f);
                                    e((jh.m) eVar.f22488p, cVar);
                                    eVar = eVar3;
                                } else {
                                    throw new ConcurrentModificationException();
                                }
                            } else {
                                throw new NoSuchElementException();
                            }
                        } else {
                            cVar.e0();
                            return;
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Couldn't write " + mVar.getClass());
                }
            } else {
                cVar.m0();
            }
        }

        @Override // jh.w
        public final jh.m a(ph.a aVar) {
            String str;
            boolean z10;
            jh.m mVar;
            jh.m mVar2;
            if (aVar instanceof com.google.gson.internal.bind.a) {
                com.google.gson.internal.bind.a aVar2 = (com.google.gson.internal.bind.a) aVar;
                ph.b O0 = aVar2.O0();
                if (O0 != ph.b.NAME && O0 != ph.b.END_ARRAY && O0 != ph.b.END_OBJECT && O0 != ph.b.END_DOCUMENT) {
                    jh.m mVar3 = (jh.m) aVar2.Y0();
                    aVar2.U0();
                    return mVar3;
                }
                throw new IllegalStateException("Unexpected " + O0 + " when reading a JsonElement.");
            }
            ph.b O02 = aVar.O0();
            jh.m d5 = d(aVar, O02);
            if (d5 == null) {
                return c(aVar, O02);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.s0()) {
                    if (d5 instanceof jh.o) {
                        str = aVar.I0();
                    } else {
                        str = null;
                    }
                    ph.b O03 = aVar.O0();
                    jh.m d10 = d(aVar, O03);
                    if (d10 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (d10 == null) {
                        d10 = c(aVar, O03);
                    }
                    if (d5 instanceof jh.j) {
                        jh.j jVar = (jh.j) d5;
                        if (d10 == null) {
                            jVar.getClass();
                            mVar2 = jh.n.f18056a;
                        } else {
                            mVar2 = d10;
                        }
                        jVar.f18055a.add(mVar2);
                    } else {
                        jh.o oVar = (jh.o) d5;
                        if (d10 == null) {
                            oVar.getClass();
                            mVar = jh.n.f18056a;
                        } else {
                            mVar = d10;
                        }
                        oVar.f18057a.put(str, mVar);
                    }
                    if (z10) {
                        arrayDeque.addLast(d5);
                        d5 = d10;
                    }
                } else {
                    if (d5 instanceof jh.j) {
                        aVar.d0();
                    } else {
                        aVar.e0();
                    }
                    if (arrayDeque.isEmpty()) {
                        return d5;
                    }
                    d5 = (jh.m) arrayDeque.removeLast();
                }
            }
        }

        @Override // jh.w
        public final /* bridge */ /* synthetic */ void b(ph.c cVar, jh.m mVar) {
            e(mVar, cVar);
        }
    }

    /* loaded from: classes2.dex */
    public class u extends jh.w<BitSet> {
        @Override // jh.w
        public final BitSet a(ph.a aVar) {
            BitSet bitSet = new BitSet();
            aVar.a();
            ph.b O0 = aVar.O0();
            int i10 = 0;
            while (O0 != ph.b.END_ARRAY) {
                int i11 = v.f10280a[O0.ordinal()];
                boolean z10 = true;
                if (i11 != 1 && i11 != 2) {
                    if (i11 == 3) {
                        z10 = aVar.y0();
                    } else {
                        throw new JsonSyntaxException("Invalid bitset value type: " + O0 + "; at path " + aVar.i0());
                    }
                } else {
                    int G0 = aVar.G0();
                    if (G0 == 0) {
                        z10 = false;
                    } else if (G0 != 1) {
                        StringBuilder l10 = a2.p.l("Invalid bitset value ", G0, ", expected 0 or 1; at path ");
                        l10.append(aVar.n0());
                        throw new JsonSyntaxException(l10.toString());
                    }
                }
                if (z10) {
                    bitSet.set(i10);
                }
                i10++;
                O0 = aVar.O0();
            }
            aVar.d0();
            return bitSet;
        }

        @Override // jh.w
        public final void b(ph.c cVar, BitSet bitSet) {
            BitSet bitSet2 = bitSet;
            cVar.h();
            int length = bitSet2.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.u0(bitSet2.get(i10) ? 1L : 0L);
            }
            cVar.d0();
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class v {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10280a;

        static {
            int[] iArr = new int[ph.b.values().length];
            f10280a = iArr;
            try {
                iArr[ph.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10280a[ph.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10280a[ph.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10280a[ph.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10280a[ph.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10280a[ph.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class w extends jh.w<Boolean> {
        @Override // jh.w
        public final Boolean a(ph.a aVar) {
            ph.b O0 = aVar.O0();
            if (O0 == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            if (O0 == ph.b.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.M0()));
            }
            return Boolean.valueOf(aVar.y0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, Boolean bool) {
            cVar.y0(bool);
        }
    }

    /* loaded from: classes2.dex */
    public class x extends jh.w<Boolean> {
        @Override // jh.w
        public final Boolean a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            return Boolean.valueOf(aVar.M0());
        }

        @Override // jh.w
        public final void b(ph.c cVar, Boolean bool) {
            String bool2;
            Boolean bool3 = bool;
            if (bool3 == null) {
                bool2 = "null";
            } else {
                bool2 = bool3.toString();
            }
            cVar.G0(bool2);
        }
    }

    /* loaded from: classes2.dex */
    public class y extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            try {
                int G0 = aVar.G0();
                if (G0 <= 255 && G0 >= -128) {
                    return Byte.valueOf((byte) G0);
                }
                StringBuilder l10 = a2.p.l("Lossy conversion from ", G0, " to byte; at path ");
                l10.append(aVar.n0());
                throw new JsonSyntaxException(l10.toString());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            if (number == null) {
                cVar.m0();
            } else {
                cVar.u0(r4.byteValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class z extends jh.w<Number> {
        @Override // jh.w
        public final Number a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            try {
                int G0 = aVar.G0();
                if (G0 <= 65535 && G0 >= -32768) {
                    return Short.valueOf((short) G0);
                }
                StringBuilder l10 = a2.p.l("Lossy conversion from ", G0, " to short; at path ");
                l10.append(aVar.n0());
                throw new JsonSyntaxException(l10.toString());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, Number number) {
            if (number == null) {
                cVar.m0();
            } else {
                cVar.u0(r4.shortValue());
            }
        }
    }

    static {
        w wVar = new w();
        f10242c = new x();
        f10243d = new AnonymousClass32(Boolean.TYPE, Boolean.class, wVar);
        f10244e = new AnonymousClass32(Byte.TYPE, Byte.class, new y());
        f10245f = new AnonymousClass32(Short.TYPE, Short.class, new z());
        f10246g = new AnonymousClass32(Integer.TYPE, Integer.class, new a0());
        h = new AnonymousClass31(AtomicInteger.class, new jh.v(new b0()));
        f10247i = new AnonymousClass31(AtomicBoolean.class, new jh.v(new c0()));
        f10248j = new AnonymousClass31(AtomicIntegerArray.class, new jh.v(new a()));
        f10249k = new b();
        new c();
        new d();
        f10250l = new AnonymousClass32(Character.TYPE, Character.class, new e());
        f fVar = new f();
        f10251m = new g();
        f10252n = new h();
        f10253o = new i();
        f10254p = new AnonymousClass31(String.class, fVar);
        f10255q = new AnonymousClass31(StringBuilder.class, new j());
        f10256r = new AnonymousClass31(StringBuffer.class, new l());
        f10257s = new AnonymousClass31(URL.class, new m());
        f10258t = new AnonymousClass31(URI.class, new n());
        final o oVar = new o();
        final Class<InetAddress> cls = InetAddress.class;
        u = new jh.x() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* renamed from: com.google.gson.internal.bind.TypeAdapters$34$a */
            /* loaded from: classes2.dex */
            public class a extends jh.w<Object> {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Class f10274a;

                public a(Class cls) {
                    this.f10274a = cls;
                }

                @Override // jh.w
                public final Object a(ph.a aVar) {
                    Object a10 = oVar.a(aVar);
                    if (a10 != null) {
                        Class cls = this.f10274a;
                        if (!cls.isInstance(a10)) {
                            throw new JsonSyntaxException("Expected a " + cls.getName() + " but was " + a10.getClass().getName() + "; at path " + aVar.n0());
                        }
                    }
                    return a10;
                }

                @Override // jh.w
                public final void b(ph.c cVar, Object obj) {
                    oVar.b(cVar, obj);
                }
            }

            @Override // jh.x
            public final <T2> jh.w<T2> b(jh.h hVar, oh.a<T2> aVar) {
                Class<? super T2> rawType = aVar.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return new a(rawType);
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + oVar + "]";
            }
        };
        f10259v = new AnonymousClass31(UUID.class, new p());
        f10260w = new AnonymousClass31(Currency.class, new jh.v(new q()));
        final r rVar = new r();
        f10261x = new jh.x() { // from class: com.google.gson.internal.bind.TypeAdapters.33

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Class f10269a = Calendar.class;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Class f10270b = GregorianCalendar.class;

            @Override // jh.x
            public final <T> jh.w<T> b(jh.h hVar, oh.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (rawType != this.f10269a && rawType != this.f10270b) {
                    return null;
                }
                return rVar;
            }

            public final String toString() {
                return "Factory[type=" + this.f10269a.getName() + "+" + this.f10270b.getName() + ",adapter=" + rVar + "]";
            }
        };
        f10262y = new AnonymousClass31(Locale.class, new s());
        final t tVar = new t();
        f10263z = tVar;
        final Class<jh.m> cls2 = jh.m.class;
        A = new jh.x() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* renamed from: com.google.gson.internal.bind.TypeAdapters$34$a */
            /* loaded from: classes2.dex */
            public class a extends jh.w<Object> {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Class f10274a;

                public a(Class cls) {
                    this.f10274a = cls;
                }

                @Override // jh.w
                public final Object a(ph.a aVar) {
                    Object a10 = tVar.a(aVar);
                    if (a10 != null) {
                        Class cls = this.f10274a;
                        if (!cls.isInstance(a10)) {
                            throw new JsonSyntaxException("Expected a " + cls.getName() + " but was " + a10.getClass().getName() + "; at path " + aVar.n0());
                        }
                    }
                    return a10;
                }

                @Override // jh.w
                public final void b(ph.c cVar, Object obj) {
                    tVar.b(cVar, obj);
                }
            }

            @Override // jh.x
            public final <T2> jh.w<T2> b(jh.h hVar, oh.a<T2> aVar) {
                Class<? super T2> rawType = aVar.getRawType();
                if (!cls2.isAssignableFrom(rawType)) {
                    return null;
                }
                return new a(rawType);
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + tVar + "]";
            }
        };
        B = new jh.x() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // jh.x
            public final <T> jh.w<T> b(jh.h hVar, oh.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                    if (!rawType.isEnum()) {
                        rawType = rawType.getSuperclass();
                    }
                    return new d0(rawType);
                }
                return null;
            }
        };
    }

    public static <TT> jh.x a(Class<TT> cls, Class<TT> cls2, jh.w<? super TT> wVar) {
        return new AnonymousClass32(cls, cls2, wVar);
    }

    public static <TT> jh.x b(Class<TT> cls, jh.w<TT> wVar) {
        return new AnonymousClass31(cls, wVar);
    }
}
