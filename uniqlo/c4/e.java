package c4;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import c2.a;
import d2.k;
import d2.q;
import d2.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttCueParser.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f7111a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f7112b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Map<String, Integer> f7113c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map<String, Integer> f7114d;

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final s0.d f7115c = new s0.d(6);

        /* renamed from: a, reason: collision with root package name */
        public final b f7116a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7117b;

        public a(b bVar, int i10) {
            this.f7116a = bVar;
            this.f7117b = i10;
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f7118a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7119b;

        /* renamed from: c, reason: collision with root package name */
        public final String f7120c;

        /* renamed from: d, reason: collision with root package name */
        public final Set<String> f7121d;

        public b(String str, int i10, String str2, Set<String> set) {
            this.f7119b = i10;
            this.f7118a = str;
            this.f7120c = str2;
            this.f7121d = set;
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class c implements Comparable<c> {

        /* renamed from: a, reason: collision with root package name */
        public final int f7122a;

        /* renamed from: b, reason: collision with root package name */
        public final c4.c f7123b;

        public c(int i10, c4.c cVar) {
            this.f7122a = i10;
            this.f7123b = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            return Integer.compare(this.f7122a, cVar.f7122a);
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f7126c;

        /* renamed from: a, reason: collision with root package name */
        public long f7124a = 0;

        /* renamed from: b, reason: collision with root package name */
        public long f7125b = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f7127d = 2;

        /* renamed from: e, reason: collision with root package name */
        public float f7128e = -3.4028235E38f;

        /* renamed from: f, reason: collision with root package name */
        public int f7129f = 1;

        /* renamed from: g, reason: collision with root package name */
        public int f7130g = 0;
        public float h = -3.4028235E38f;

        /* renamed from: i, reason: collision with root package name */
        public int f7131i = Integer.MIN_VALUE;

        /* renamed from: j, reason: collision with root package name */
        public float f7132j = 1.0f;

        /* renamed from: k, reason: collision with root package name */
        public int f7133k = Integer.MIN_VALUE;

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0070, code lost:
        
            if (r7 == 0) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final a.C0081a a() {
            Layout.Alignment alignment;
            float f10;
            CharSequence charSequence;
            float f11 = this.h;
            float f12 = -3.4028235E38f;
            if (f11 == -3.4028235E38f) {
                int i10 = this.f7127d;
                if (i10 != 4) {
                    if (i10 != 5) {
                        f11 = 0.5f;
                    } else {
                        f11 = 1.0f;
                    }
                } else {
                    f11 = 0.0f;
                }
            }
            int i11 = this.f7131i;
            if (i11 == Integer.MIN_VALUE) {
                int i12 = this.f7127d;
                if (i12 != 1) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 != 5) {
                                i11 = 1;
                            }
                        }
                    }
                    i11 = 2;
                }
                i11 = 0;
            }
            a.C0081a c0081a = new a.C0081a();
            int i13 = this.f7127d;
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            if (i13 != 5) {
                                androidx.activity.b.n("Unknown textAlignment: ", i13, "WebvttCueParser");
                                alignment = null;
                            }
                        }
                    }
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
                c0081a.f7045c = alignment;
                f10 = this.f7128e;
                int i14 = this.f7129f;
                if (f10 != -3.4028235E38f || i14 != 0 || (f10 >= 0.0f && f10 <= 1.0f)) {
                    if (f10 == -3.4028235E38f) {
                        f12 = f10;
                    }
                    c0081a.f7047e = f12;
                    c0081a.f7048f = i14;
                    c0081a.f7049g = this.f7130g;
                    c0081a.h = f11;
                    c0081a.f7050i = i11;
                    float f13 = this.f7132j;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new IllegalStateException(String.valueOf(i11));
                            }
                        } else if (f11 <= 0.5f) {
                            f11 *= 2.0f;
                        } else {
                            f11 = (1.0f - f11) * 2.0f;
                        }
                    } else {
                        f11 = 1.0f - f11;
                    }
                    c0081a.f7053l = Math.min(f13, f11);
                    c0081a.f7057p = this.f7133k;
                    charSequence = this.f7126c;
                    if (charSequence != null) {
                        c0081a.f7043a = charSequence;
                    }
                    return c0081a;
                }
                f12 = 1.0f;
                c0081a.f7047e = f12;
                c0081a.f7048f = i14;
                c0081a.f7049g = this.f7130g;
                c0081a.h = f11;
                c0081a.f7050i = i11;
                float f132 = this.f7132j;
                if (i11 != 0) {
                }
                c0081a.f7053l = Math.min(f132, f11);
                c0081a.f7057p = this.f7133k;
                charSequence = this.f7126c;
                if (charSequence != null) {
                }
                return c0081a;
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
            c0081a.f7045c = alignment;
            f10 = this.f7128e;
            int i142 = this.f7129f;
            if (f10 != -3.4028235E38f) {
            }
            if (f10 == -3.4028235E38f) {
            }
            c0081a.f7047e = f12;
            c0081a.f7048f = i142;
            c0081a.f7049g = this.f7130g;
            c0081a.h = f11;
            c0081a.f7050i = i11;
            float f1322 = this.f7132j;
            if (i11 != 0) {
            }
            c0081a.f7053l = Math.min(f1322, f11);
            c0081a.f7057p = this.f7133k;
            charSequence = this.f7126c;
            if (charSequence != null) {
            }
            return c0081a;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f7113c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f7114d = Collections.unmodifiableMap(hashMap2);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, b bVar, String str, List list, List list2) {
        char c10;
        char c11;
        char c12;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14 = bVar.f7119b;
        int length = spannableStringBuilder.length();
        String str2 = bVar.f7118a;
        str2.getClass();
        int hashCode = str2.hashCode();
        int i15 = -1;
        if (hashCode != 0) {
            if (hashCode != 105) {
                if (hashCode != 3314158) {
                    if (hashCode != 3511770) {
                        if (hashCode != 98) {
                            if (hashCode != 99) {
                                if (hashCode != 117) {
                                    if (hashCode == 118 && str2.equals("v")) {
                                        c10 = 5;
                                    }
                                    c10 = 65535;
                                } else {
                                    if (str2.equals("u")) {
                                        c10 = 4;
                                    }
                                    c10 = 65535;
                                }
                            } else {
                                if (str2.equals("c")) {
                                    c10 = 2;
                                }
                                c10 = 65535;
                            }
                        } else {
                            if (str2.equals("b")) {
                                c10 = 1;
                            }
                            c10 = 65535;
                        }
                    } else {
                        if (str2.equals("ruby")) {
                            c10 = 7;
                        }
                        c10 = 65535;
                    }
                } else {
                    if (str2.equals("lang")) {
                        c10 = 6;
                    }
                    c10 = 65535;
                }
            } else {
                if (str2.equals("i")) {
                    c10 = 3;
                }
                c10 = 65535;
            }
        } else {
            if (str2.equals("")) {
                c10 = 0;
            }
            c10 = 65535;
        }
        switch (c10) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i14, length, 33);
                break;
            case 2:
                for (String str3 : bVar.f7121d) {
                    Map<String, Integer> map = f7113c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str3).intValue()), i14, length, 33);
                    } else {
                        Map<String, Integer> map2 = f7114d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str3).intValue()), i14, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i14, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
                break;
            case 7:
                int c13 = c(list2, str, bVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, a.f7115c);
                int i16 = bVar.f7119b;
                int i17 = 0;
                int i18 = 0;
                while (i17 < arrayList.size()) {
                    if ("rt".equals(((a) arrayList.get(i17)).f7116a.f7118a)) {
                        a aVar = (a) arrayList.get(i17);
                        int c14 = c(list2, str, aVar.f7116a);
                        if (c14 == i15) {
                            if (c13 != i15) {
                                c14 = c13;
                            } else {
                                c14 = 1;
                            }
                        }
                        int i19 = aVar.f7116a.f7119b - i18;
                        int i20 = aVar.f7117b - i18;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i19, i20);
                        spannableStringBuilder.delete(i19, i20);
                        spannableStringBuilder.setSpan(new c2.e(subSequence.toString(), c14), i16, i19, 33);
                        i18 = subSequence.length() + i18;
                        i16 = i19;
                    }
                    i17++;
                    i15 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList b9 = b(list2, str, bVar);
        for (int i21 = 0; i21 < b9.size(); i21++) {
            c4.c cVar = ((c) b9.get(i21)).f7123b;
            if (cVar != null) {
                int i22 = cVar.f7102l;
                if (i22 == -1 && cVar.f7103m == -1) {
                    i10 = -1;
                } else {
                    if (i22 == 1) {
                        c11 = 1;
                    } else {
                        c11 = 0;
                    }
                    if (cVar.f7103m == 1) {
                        c12 = 2;
                    } else {
                        c12 = 0;
                    }
                    i10 = c12 | c11;
                }
                if (i10 != -1) {
                    int i23 = cVar.f7102l;
                    if (i23 == -1 && cVar.f7103m == -1) {
                        i13 = -1;
                    } else {
                        if (i23 == 1) {
                            i11 = 1;
                        } else {
                            i11 = 0;
                        }
                        if (cVar.f7103m == 1) {
                            i12 = 2;
                        } else {
                            i12 = 0;
                        }
                        i13 = i11 | i12;
                    }
                    fe.b.h(spannableStringBuilder, new StyleSpan(i13), i14, length);
                }
                if (cVar.f7100j == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), i14, length, 33);
                }
                if (cVar.f7101k == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
                }
                if (cVar.f7098g) {
                    if (cVar.f7098g) {
                        fe.b.h(spannableStringBuilder, new ForegroundColorSpan(cVar.f7097f), i14, length);
                    } else {
                        throw new IllegalStateException("Font color not defined");
                    }
                }
                if (cVar.f7099i) {
                    if (cVar.f7099i) {
                        fe.b.h(spannableStringBuilder, new BackgroundColorSpan(cVar.h), i14, length);
                    } else {
                        throw new IllegalStateException("Background color not defined.");
                    }
                }
                if (cVar.f7096e != null) {
                    fe.b.h(spannableStringBuilder, new TypefaceSpan(cVar.f7096e), i14, length);
                }
                int i24 = cVar.f7104n;
                if (i24 != 1) {
                    if (i24 != 2) {
                        if (i24 == 3) {
                            fe.b.h(spannableStringBuilder, new RelativeSizeSpan(cVar.f7105o / 100.0f), i14, length);
                        }
                    } else {
                        fe.b.h(spannableStringBuilder, new RelativeSizeSpan(cVar.f7105o), i14, length);
                    }
                } else {
                    fe.b.h(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.f7105o, true), i14, length);
                }
                if (cVar.f7107q) {
                    spannableStringBuilder.setSpan(new c2.c(), i14, length, 33);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(List list, String str, b bVar) {
        int i10;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4.c cVar = (c4.c) list.get(i11);
            String str2 = bVar.f7118a;
            if (cVar.f7092a.isEmpty() && cVar.f7093b.isEmpty() && cVar.f7094c.isEmpty() && cVar.f7095d.isEmpty()) {
                i10 = TextUtils.isEmpty(str2);
            } else {
                int a10 = c4.c.a(cVar.f7095d, c4.c.a(cVar.f7093b, c4.c.a(cVar.f7092a, 0, 1073741824, str), 2, str2), 4, bVar.f7120c);
                if (a10 != -1) {
                    if (bVar.f7121d.containsAll(cVar.f7094c)) {
                        i10 = a10 + (cVar.f7094c.size() * 4);
                    }
                }
                i10 = 0;
            }
            if (i10 > 0) {
                arrayList.add(new c(i10, cVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List<c4.c> list, String str, b bVar) {
        ArrayList b9 = b(list, str, bVar);
        for (int i10 = 0; i10 < b9.size(); i10++) {
            int i11 = ((c) b9.get(i10)).f7123b.f7106p;
            if (i11 != -1) {
                return i11;
            }
        }
        return -1;
    }

    public static c4.d d(String str, Matcher matcher, q qVar, ArrayList arrayList) {
        d dVar = new d();
        try {
            String group = matcher.group(1);
            group.getClass();
            dVar.f7124a = g.c(group);
            String group2 = matcher.group(2);
            group2.getClass();
            dVar.f7125b = g.c(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            e(group3, dVar);
            StringBuilder sb2 = new StringBuilder();
            String g4 = qVar.g();
            while (!TextUtils.isEmpty(g4)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(g4.trim());
                g4 = qVar.g();
            }
            dVar.f7126c = f(str, sb2.toString(), arrayList);
            return new c4.d(dVar.a().a(), dVar.f7124a, dVar.f7125b);
        } catch (NumberFormatException unused) {
            k.f("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0099, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c6, code lost:
    
        if (r7.equals("start") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0084, code lost:
    
        switch(r15) {
            case 0: goto L45;
            case 1: goto L45;
            case 2: goto L44;
            case 3: goto L43;
            case 4: goto L42;
            case 5: goto L41;
            default: goto L40;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0087, code lost:
    
        d2.k.f("WebvttCueParser", "Invalid alignment value: ".concat(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0091, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x009a, code lost:
    
        r19.f7127d = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0093, code lost:
    
        r3 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0095, code lost:
    
        r3 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0097, code lost:
    
        r3 = 3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x00f9. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(String str, d dVar) {
        int i10;
        Matcher matcher = f7112b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            int i11 = 2;
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    g(group2, dVar);
                } else {
                    char c10 = 5;
                    char c11 = 65535;
                    if ("align".equals(group)) {
                        switch (group2.hashCode()) {
                            case -1364013995:
                                if (group2.equals("center")) {
                                    c11 = 0;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (group2.equals("middle")) {
                                    c11 = 1;
                                    break;
                                }
                                break;
                            case 100571:
                                if (group2.equals("end")) {
                                    c11 = 2;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (group2.equals("left")) {
                                    c11 = 3;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (group2.equals("right")) {
                                    c11 = 4;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (group2.equals("start")) {
                                    c11 = 5;
                                    break;
                                }
                                break;
                        }
                    } else if ("position".equals(group)) {
                        int indexOf = group2.indexOf(44);
                        if (indexOf != -1) {
                            String substring = group2.substring(indexOf + 1);
                            substring.getClass();
                            switch (substring.hashCode()) {
                                case -1842484672:
                                    if (substring.equals("line-left")) {
                                        c10 = 0;
                                        break;
                                    }
                                    break;
                                case -1364013995:
                                    if (substring.equals("center")) {
                                        c10 = 1;
                                        break;
                                    }
                                    break;
                                case -1276788989:
                                    if (substring.equals("line-right")) {
                                        c10 = 2;
                                        break;
                                    }
                                    break;
                                case -1074341483:
                                    if (substring.equals("middle")) {
                                        c10 = 3;
                                        break;
                                    }
                                    break;
                                case 100571:
                                    if (substring.equals("end")) {
                                        c10 = 4;
                                        break;
                                    }
                                    break;
                                case 109757538:
                                    break;
                            }
                            c10 = 65535;
                            switch (c10) {
                                case 0:
                                case 5:
                                    i11 = 0;
                                    break;
                                case 1:
                                case 3:
                                    i11 = 1;
                                    break;
                                case 2:
                                case 4:
                                    break;
                                default:
                                    k.f("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                                    i11 = Integer.MIN_VALUE;
                                    break;
                            }
                            dVar.f7131i = i11;
                            group2 = group2.substring(0, indexOf);
                        }
                        dVar.h = g.b(group2);
                    } else if ("size".equals(group)) {
                        dVar.f7132j = g.b(group2);
                    } else if ("vertical".equals(group)) {
                        if (!group2.equals("lr")) {
                            if (!group2.equals("rl")) {
                                k.f("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                                i10 = Integer.MIN_VALUE;
                            } else {
                                i10 = 1;
                            }
                        } else {
                            i10 = 2;
                        }
                        dVar.f7133k = i10;
                    } else {
                        k.f("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                    }
                }
            } catch (NumberFormatException unused) {
                k.f("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01f3, code lost:
    
        switch(r13) {
            case 0: goto L140;
            case 1: goto L139;
            case 2: goto L138;
            case 3: goto L137;
            default: goto L136;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01f6, code lost:
    
        d2.k.f("WebvttCueParser", "ignoring unsupported entity: '&" + r7 + ";'");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x021e, code lost:
    
        if (r9 != r12) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0220, code lost:
    
        r3.append((java.lang.CharSequence) " ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0223, code lost:
    
        r7 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x020f, code lost:
    
        r3.append(' ');
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0213, code lost:
    
        r3.append('&');
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0217, code lost:
    
        r3.append('<');
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x021b, code lost:
    
        r3.append('>');
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannedString f(String str, String str2, List<c4.c> list) {
        boolean z10;
        boolean z11;
        int i10;
        char c10;
        boolean z12;
        char c11;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            String str3 = "";
            if (i11 < str2.length()) {
                char charAt = str2.charAt(i11);
                if (charAt != '&') {
                    if (charAt != '<') {
                        spannableStringBuilder.append(charAt);
                        i11++;
                    } else {
                        int i12 = i11 + 1;
                        if (i12 < str2.length()) {
                            if (str2.charAt(i12) == '/') {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            int indexOf = str2.indexOf(62, i12);
                            if (indexOf == -1) {
                                i12 = str2.length();
                            } else {
                                i12 = indexOf + 1;
                            }
                            int i13 = i12 - 2;
                            if (str2.charAt(i13) == '/') {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10) {
                                i10 = 2;
                            } else {
                                i10 = 1;
                            }
                            int i14 = i11 + i10;
                            if (!z11) {
                                i13 = i12 - 1;
                            }
                            String substring = str2.substring(i14, i13);
                            if (!substring.trim().isEmpty()) {
                                String trim = substring.trim();
                                ac.g.c(!trim.isEmpty());
                                int i15 = y.f11361a;
                                String str4 = trim.split("[ \\.]", 2)[0];
                                str4.getClass();
                                int hashCode = str4.hashCode();
                                if (hashCode != 98) {
                                    if (hashCode != 99) {
                                        if (hashCode != 105) {
                                            if (hashCode != 3650) {
                                                if (hashCode != 3314158) {
                                                    if (hashCode != 3511770) {
                                                        if (hashCode != 117) {
                                                            if (hashCode == 118 && str4.equals("v")) {
                                                                c10 = 4;
                                                                switch (c10) {
                                                                    case 0:
                                                                    case 1:
                                                                    case 2:
                                                                    case 3:
                                                                    case 4:
                                                                    case 5:
                                                                    case 6:
                                                                    case 7:
                                                                        z12 = true;
                                                                        break;
                                                                    default:
                                                                        z12 = false;
                                                                        break;
                                                                }
                                                                if (z12) {
                                                                    if (!z10) {
                                                                        if (!z11) {
                                                                            int length = spannableStringBuilder.length();
                                                                            String trim2 = substring.trim();
                                                                            ac.g.c(!trim2.isEmpty());
                                                                            int indexOf2 = trim2.indexOf(" ");
                                                                            if (indexOf2 == -1) {
                                                                                c11 = 0;
                                                                            } else {
                                                                                str3 = trim2.substring(indexOf2).trim();
                                                                                c11 = 0;
                                                                                trim2 = trim2.substring(0, indexOf2);
                                                                            }
                                                                            String[] split = trim2.split("\\.", -1);
                                                                            String str5 = split[c11];
                                                                            HashSet hashSet = new HashSet();
                                                                            for (int i16 = 1; i16 < split.length; i16++) {
                                                                                hashSet.add(split[i16]);
                                                                            }
                                                                            arrayDeque.push(new b(str5, length, str3, hashSet));
                                                                        }
                                                                    }
                                                                    while (!arrayDeque.isEmpty()) {
                                                                        b bVar = (b) arrayDeque.pop();
                                                                        a(spannableStringBuilder, bVar, str, arrayList, list);
                                                                        if (!arrayDeque.isEmpty()) {
                                                                            arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                                                        } else {
                                                                            arrayList.clear();
                                                                        }
                                                                        if (bVar.f7118a.equals(str4)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c10 = 65535;
                                                            switch (c10) {
                                                            }
                                                            if (z12) {
                                                            }
                                                        } else {
                                                            if (str4.equals("u")) {
                                                                c10 = 3;
                                                                switch (c10) {
                                                                }
                                                                if (z12) {
                                                                }
                                                            }
                                                            c10 = 65535;
                                                            switch (c10) {
                                                            }
                                                            if (z12) {
                                                            }
                                                        }
                                                    } else {
                                                        if (str4.equals("ruby")) {
                                                            c10 = 7;
                                                            switch (c10) {
                                                            }
                                                            if (z12) {
                                                            }
                                                        }
                                                        c10 = 65535;
                                                        switch (c10) {
                                                        }
                                                        if (z12) {
                                                        }
                                                    }
                                                } else {
                                                    if (str4.equals("lang")) {
                                                        c10 = 6;
                                                        switch (c10) {
                                                        }
                                                        if (z12) {
                                                        }
                                                    }
                                                    c10 = 65535;
                                                    switch (c10) {
                                                    }
                                                    if (z12) {
                                                    }
                                                }
                                            } else {
                                                if (str4.equals("rt")) {
                                                    c10 = 5;
                                                    switch (c10) {
                                                    }
                                                    if (z12) {
                                                    }
                                                }
                                                c10 = 65535;
                                                switch (c10) {
                                                }
                                                if (z12) {
                                                }
                                            }
                                        } else {
                                            if (str4.equals("i")) {
                                                c10 = 2;
                                                switch (c10) {
                                                }
                                                if (z12) {
                                                }
                                            }
                                            c10 = 65535;
                                            switch (c10) {
                                            }
                                            if (z12) {
                                            }
                                        }
                                    } else {
                                        if (str4.equals("c")) {
                                            c10 = 1;
                                            switch (c10) {
                                            }
                                            if (z12) {
                                            }
                                        }
                                        c10 = 65535;
                                        switch (c10) {
                                        }
                                        if (z12) {
                                        }
                                    }
                                } else {
                                    if (str4.equals("b")) {
                                        c10 = 0;
                                        switch (c10) {
                                        }
                                        if (z12) {
                                        }
                                    }
                                    c10 = 65535;
                                    switch (c10) {
                                    }
                                    if (z12) {
                                    }
                                }
                            }
                        }
                        i11 = i12;
                    }
                } else {
                    i11++;
                    int indexOf3 = str2.indexOf(59, i11);
                    int indexOf4 = str2.indexOf(32, i11);
                    char c12 = 65535;
                    if (indexOf3 == -1) {
                        indexOf3 = indexOf4;
                    } else if (indexOf4 != -1) {
                        indexOf3 = Math.min(indexOf3, indexOf4);
                    }
                    if (indexOf3 != -1) {
                        String substring2 = str2.substring(i11, indexOf3);
                        substring2.getClass();
                        switch (substring2.hashCode()) {
                            case 3309:
                                if (substring2.equals("gt")) {
                                    c12 = 0;
                                    break;
                                }
                                break;
                            case 3464:
                                if (substring2.equals("lt")) {
                                    c12 = 1;
                                    break;
                                }
                                break;
                            case 96708:
                                if (substring2.equals("amp")) {
                                    c12 = 2;
                                    break;
                                }
                                break;
                            case 3374865:
                                if (substring2.equals("nbsp")) {
                                    c12 = 3;
                                    break;
                                }
                                break;
                        }
                    } else {
                        spannableStringBuilder.append(charAt);
                    }
                }
            } else {
                while (!arrayDeque.isEmpty()) {
                    a(spannableStringBuilder, (b) arrayDeque.pop(), str, arrayList, list);
                }
                a(spannableStringBuilder, new b("", 0, "", Collections.emptySet()), str, Collections.emptyList(), list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
        }
    }

    public static void g(String str, d dVar) {
        int indexOf = str.indexOf(44);
        char c10 = 65535;
        if (indexOf != -1) {
            String substring = str.substring(indexOf + 1);
            substring.getClass();
            int i10 = 2;
            switch (substring.hashCode()) {
                case -1364013995:
                    if (substring.equals("center")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1074341483:
                    if (substring.equals("middle")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (substring.equals("end")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 109757538:
                    if (substring.equals("start")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    break;
                case 3:
                    i10 = 0;
                    break;
                default:
                    k.f("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                    i10 = Integer.MIN_VALUE;
                    break;
            }
            dVar.f7130g = i10;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            dVar.f7128e = g.b(str);
            dVar.f7129f = 0;
        } else {
            dVar.f7128e = Integer.parseInt(str);
            dVar.f7129f = 1;
        }
    }
}
