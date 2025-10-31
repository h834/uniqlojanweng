package androidx.media3.ui;

import ac.g;
import ag.x;
import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import androidx.media3.ui.SubtitleView;
import androidx.media3.ui.d;
import d2.y;
import f4.s;
import f4.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import mp.t;
import xd.o0;

/* compiled from: WebViewSubtitleOutput.java */
/* loaded from: classes.dex */
public final class f extends FrameLayout implements SubtitleView.a {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.ui.a f5395a;

    /* renamed from: b, reason: collision with root package name */
    public final u f5396b;

    /* renamed from: c, reason: collision with root package name */
    public List<c2.a> f5397c;

    /* renamed from: d, reason: collision with root package name */
    public f4.a f5398d;

    /* renamed from: e, reason: collision with root package name */
    public float f5399e;

    /* renamed from: f, reason: collision with root package name */
    public int f5400f;

    /* renamed from: i, reason: collision with root package name */
    public float f5401i;

    /* compiled from: WebViewSubtitleOutput.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5402a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f5402a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5402a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5402a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context) {
        super(context, null);
        this.f5397c = Collections.emptyList();
        this.f5398d = f4.a.f13492g;
        this.f5399e = 0.0533f;
        this.f5400f = 0;
        this.f5401i = 0.08f;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f5395a = aVar;
        u uVar = new u(context);
        this.f5396b = uVar;
        uVar.setBackgroundColor(0);
        addView(aVar);
        addView(uVar);
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(List<c2.a> list, f4.a aVar, float f10, int i10, float f11) {
        this.f5398d = aVar;
        this.f5399e = f10;
        this.f5400f = i10;
        this.f5401i = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2.a aVar2 = list.get(i11);
            if (aVar2.f7030d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.f5397c.isEmpty() || !arrayList2.isEmpty()) {
            this.f5397c = arrayList2;
            c();
        }
        this.f5395a.a(arrayList, aVar, f10, i10, f11);
        invalidate();
    }

    public final String b(int i10, float f10) {
        float b9 = s.b(f10, i10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (b9 == -3.4028235E38f) {
            return "unset";
        }
        return y.l("%.2fpx", Float.valueOf(b9 / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0488, code lost:
    
        if (((android.text.style.TypefaceSpan) r15).getFamily() != null) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x01d8, code lost:
    
        if (r3 != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x01e0, code lost:
    
        r0 = 2;
        r24 = r23;
        r23 = "top";
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x01de, code lost:
    
        r23 = "right";
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x01db, code lost:
    
        if (r3 != 0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        String l10;
        float f10;
        int i10;
        float f11;
        String l11;
        int i11;
        String str;
        Object obj;
        int i12;
        int i13;
        Object obj2;
        String str2;
        int i14;
        int i15;
        String str3;
        CharSequence charSequence;
        String str4;
        c2.a aVar;
        String str5;
        String str6;
        String str7;
        Object obj3;
        String str8;
        String str9;
        String str10;
        d.a aVar2;
        String str11;
        int i16;
        float f12;
        String str12;
        String str13;
        int i17;
        String str14;
        String l12;
        String str15;
        float size;
        String str16;
        String str17;
        float f13;
        int i18;
        String str18;
        Layout.Alignment alignment;
        Object obj4;
        String str19;
        boolean z10;
        String l13;
        int i19;
        int i20;
        f fVar = this;
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr = new Object[4];
        int i21 = 0;
        objArr[0] = t.K(fVar.f5398d.f13493a);
        int i22 = 1;
        objArr[1] = fVar.b(fVar.f5400f, fVar.f5399e);
        int i23 = 2;
        objArr[2] = Float.valueOf(1.2f);
        f4.a aVar3 = fVar.f5398d;
        int i24 = aVar3.f13496d;
        int i25 = aVar3.f13497e;
        if (i24 != 1) {
            if (i24 != 2) {
                if (i24 != 3) {
                    if (i24 != 4) {
                        l10 = "unset";
                    } else {
                        l10 = y.l("-0.05em -0.05em 0.15em %s", t.K(i25));
                    }
                } else {
                    l10 = y.l("0.06em 0.08em 0.15em %s", t.K(i25));
                }
            } else {
                l10 = y.l("0.1em 0.12em 0.15em %s", t.K(i25));
            }
        } else {
            l10 = y.l("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", t.K(i25));
        }
        objArr[3] = l10;
        sb2.append(y.l("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr));
        HashMap hashMap = new HashMap();
        String str20 = "background-color:%s;";
        hashMap.put(".default_bg,.default_bg *", y.l("background-color:%s;", t.K(fVar.f5398d.f13494b)));
        int i26 = 0;
        while (i21 < fVar.f5397c.size()) {
            c2.a aVar4 = fVar.f5397c.get(i21);
            float f14 = aVar4.f7034p;
            if (f14 != -3.4028235E38f) {
                f10 = f14 * 100.0f;
            } else {
                f10 = 50.0f;
            }
            int i27 = aVar4.f7035q;
            if (i27 != i22) {
                if (i27 != i23) {
                    i10 = i26;
                } else {
                    i10 = -100;
                }
            } else {
                i10 = -50;
            }
            float f15 = aVar4.f7031e;
            int i28 = aVar4.f7041x;
            if (f15 != -3.4028235E38f) {
                if (aVar4.f7032f != i22) {
                    Object[] objArr2 = new Object[i22];
                    objArr2[i26] = Float.valueOf(f15 * 100.0f);
                    l13 = y.l("%.2f%%", objArr2);
                    int i29 = aVar4.f7033i;
                    if (i28 == i22) {
                        if (i29 != i22) {
                            if (i29 != i23) {
                                i20 = i26;
                            } else {
                                i20 = -100;
                            }
                        } else {
                            i20 = -50;
                        }
                        i19 = -i20;
                    } else if (i29 != i22) {
                        if (i29 != i23) {
                            i19 = i26;
                        } else {
                            i19 = -100;
                        }
                    } else {
                        i19 = -50;
                    }
                    i11 = i19;
                } else if (f15 >= 0.0f) {
                    Object[] objArr3 = new Object[i22];
                    objArr3[i26] = Float.valueOf(f15 * 1.2f);
                    l13 = y.l("%.2fem", objArr3);
                    i11 = i26;
                } else {
                    Object[] objArr4 = new Object[i22];
                    objArr4[i26] = Float.valueOf(((-f15) - 1.0f) * 1.2f);
                    l13 = y.l("%.2fem", objArr4);
                    i11 = i26;
                    i26 = i22;
                }
                l11 = l13;
                f11 = 100.0f;
            } else {
                Object[] objArr5 = new Object[i22];
                f11 = 100.0f;
                objArr5[i26] = Float.valueOf((1.0f - fVar.f5401i) * 100.0f);
                l11 = y.l("%.2f%%", objArr5);
                i11 = -100;
            }
            float f16 = aVar4.f7036r;
            if (f16 != -3.4028235E38f) {
                Object[] objArr6 = new Object[i22];
                objArr6[0] = Float.valueOf(f16 * f11);
                str = y.l("%.2f%%", objArr6);
            } else {
                str = "fit-content";
            }
            Layout.Alignment alignment2 = aVar4.f7028b;
            if (alignment2 == null) {
                i12 = 2;
                obj = "start";
            } else {
                int i30 = a.f5402a[alignment2.ordinal()];
                obj = "start";
                if (i30 != 1) {
                    if (i30 != 2) {
                        i12 = 2;
                    } else {
                        i12 = 2;
                        i13 = i10;
                        obj2 = "end";
                    }
                } else {
                    i12 = 2;
                    i13 = i10;
                    obj2 = obj;
                }
                if (i28 == 1) {
                    if (i28 != i12) {
                        str2 = "horizontal-tb";
                    } else {
                        str2 = "vertical-lr";
                    }
                } else {
                    str2 = "vertical-rl";
                }
                String b9 = fVar.b(aVar4.f7039v, aVar4.f7040w);
                if (!aVar4.f7038t) {
                    i14 = aVar4.u;
                } else {
                    i14 = fVar.f5398d.f13495c;
                }
                String K = t.K(i14);
                String str21 = "left";
                String str22 = "top";
                if (i28 == 1) {
                    if (i28 != 2) {
                        if (i26 != 0) {
                            str22 = "bottom";
                        }
                        i15 = 2;
                    }
                }
                if (i28 == i15 && i28 != 1) {
                    str3 = "width";
                    int i31 = i13;
                    i13 = i11;
                    i11 = i31;
                } else {
                    str3 = "height";
                }
                float f17 = getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = d.f5384a;
                StringBuilder sb3 = sb2;
                charSequence = aVar4.f7027a;
                if (charSequence == null) {
                    str4 = "";
                    if (!(charSequence instanceof Spanned)) {
                        aVar2 = new d.a(d.a(charSequence), o0.f35472i);
                    } else {
                        Spanned spanned = (Spanned) charSequence;
                        HashSet hashSet = new HashSet();
                        aVar = aVar4;
                        str5 = K;
                        str6 = b9;
                        BackgroundColorSpan[] backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        int length = backgroundColorSpanArr.length;
                        int i32 = 0;
                        while (i32 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i32].getBackgroundColor()));
                            i32++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        HashMap hashMap2 = new HashMap();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            String f18 = x.f("bg_", intValue);
                            hashMap2.put(x.i(".", f18, ",.", f18, " *"), y.l(str20, t.K(intValue)));
                            it = it;
                            str2 = str2;
                            obj2 = obj2;
                        }
                        str7 = str2;
                        obj3 = obj2;
                        SparseArray sparseArray = new SparseArray();
                        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
                        int length2 = spans.length;
                        int i33 = 0;
                        while (i33 < length2) {
                            Object obj5 = spans[i33];
                            Object[] objArr7 = spans;
                            boolean z11 = obj5 instanceof StrikethroughSpan;
                            String str23 = null;
                            if (z11) {
                                str13 = str3;
                                f12 = f17;
                                str12 = str;
                                i16 = length2;
                                l12 = "<span style='text-decoration:line-through;'>";
                                str11 = str20;
                            } else {
                                str11 = str20;
                                if (obj5 instanceof ForegroundColorSpan) {
                                    i16 = length2;
                                    str15 = y.l("<span style='color:%s;'>", t.K(((ForegroundColorSpan) obj5).getForegroundColor()));
                                } else {
                                    i16 = length2;
                                    if (obj5 instanceof BackgroundColorSpan) {
                                        str15 = y.l("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj5).getBackgroundColor()));
                                    } else if (obj5 instanceof c2.c) {
                                        str15 = "<span style='text-combine-upright:all;'>";
                                    } else if (obj5 instanceof AbsoluteSizeSpan) {
                                        AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj5;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f17;
                                        }
                                        str15 = y.l("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
                                    } else {
                                        if (obj5 instanceof RelativeSizeSpan) {
                                            str15 = y.l("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj5).getSizeChange() * 100.0f));
                                        } else if (obj5 instanceof TypefaceSpan) {
                                            String family = ((TypefaceSpan) obj5).getFamily();
                                            if (family != null) {
                                                str15 = y.l("<span style='font-family:\"%s\";'>", family);
                                            }
                                            str13 = str3;
                                            f12 = f17;
                                            str12 = str;
                                            l12 = null;
                                        } else if (obj5 instanceof StyleSpan) {
                                            int style = ((StyleSpan) obj5).getStyle();
                                            if (style != 1) {
                                                if (style != 2) {
                                                    if (style == 3) {
                                                        str15 = "<b><i>";
                                                    }
                                                    str13 = str3;
                                                    f12 = f17;
                                                    str12 = str;
                                                    l12 = null;
                                                } else {
                                                    str15 = "<i>";
                                                }
                                            } else {
                                                str15 = "<b>";
                                            }
                                        } else if (obj5 instanceof c2.e) {
                                            int i34 = ((c2.e) obj5).f7064b;
                                            if (i34 != -1) {
                                                if (i34 != 1) {
                                                    if (i34 == 2) {
                                                        str15 = "<ruby style='ruby-position:under;'>";
                                                    }
                                                    str13 = str3;
                                                    f12 = f17;
                                                    str12 = str;
                                                    l12 = null;
                                                } else {
                                                    str15 = "<ruby style='ruby-position:over;'>";
                                                }
                                            } else {
                                                str15 = "<ruby style='ruby-position:unset;'>";
                                            }
                                        } else if (obj5 instanceof UnderlineSpan) {
                                            str15 = "<u>";
                                        } else {
                                            if (obj5 instanceof c2.f) {
                                                c2.f fVar2 = (c2.f) obj5;
                                                int i35 = fVar2.f7065a;
                                                f12 = f17;
                                                StringBuilder sb4 = new StringBuilder();
                                                str12 = str;
                                                int i36 = fVar2.f7066b;
                                                str13 = str3;
                                                if (i36 != 1) {
                                                    i17 = 2;
                                                    if (i36 == 2) {
                                                        sb4.append("open ");
                                                    }
                                                } else {
                                                    i17 = 2;
                                                    sb4.append("filled ");
                                                }
                                                if (i35 != 0) {
                                                    if (i35 != 1) {
                                                        if (i35 != i17) {
                                                            if (i35 != 3) {
                                                                sb4.append("unset");
                                                            } else {
                                                                sb4.append("sesame");
                                                            }
                                                        } else {
                                                            sb4.append("dot");
                                                        }
                                                    } else {
                                                        sb4.append("circle");
                                                    }
                                                } else {
                                                    sb4.append("none");
                                                }
                                                String sb5 = sb4.toString();
                                                if (fVar2.f7067c != 2) {
                                                    str14 = "over right";
                                                } else {
                                                    str14 = "under left";
                                                }
                                                l12 = y.l("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", sb5, str14);
                                            }
                                            str13 = str3;
                                            f12 = f17;
                                            str12 = str;
                                            l12 = null;
                                        }
                                        str13 = str3;
                                        f12 = f17;
                                        l12 = str15;
                                        str12 = str;
                                    }
                                }
                                str13 = str3;
                                f12 = f17;
                                l12 = str15;
                                str12 = str;
                            }
                            if (!z11 && !(obj5 instanceof ForegroundColorSpan) && !(obj5 instanceof BackgroundColorSpan) && !(obj5 instanceof c2.c) && !(obj5 instanceof AbsoluteSizeSpan) && !(obj5 instanceof RelativeSizeSpan) && !(obj5 instanceof c2.f)) {
                                if (!(obj5 instanceof TypefaceSpan)) {
                                    if (obj5 instanceof StyleSpan) {
                                        int style2 = ((StyleSpan) obj5).getStyle();
                                        if (style2 != 1) {
                                            if (style2 != 2) {
                                                if (style2 == 3) {
                                                    str17 = "</i></b>";
                                                }
                                            } else {
                                                str17 = "</i>";
                                            }
                                        } else {
                                            str17 = "</b>";
                                        }
                                        str23 = str17;
                                    } else {
                                        if (obj5 instanceof c2.e) {
                                            str17 = "<rt>" + d.a(((c2.e) obj5).f7063a) + "</rt></ruby>";
                                        } else if (obj5 instanceof UnderlineSpan) {
                                            str17 = "</u>";
                                        }
                                        str23 = str17;
                                    }
                                }
                                str16 = str23;
                                int spanStart = spanned.getSpanStart(obj5);
                                int spanEnd = spanned.getSpanEnd(obj5);
                                if (l12 == null) {
                                    str16.getClass();
                                    d.b bVar = new d.b(spanStart, spanEnd, l12, str16);
                                    d.c cVar = (d.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new d.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f5393a.add(bVar);
                                    d.c cVar2 = (d.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new d.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f5394b.add(bVar);
                                }
                                i33++;
                                spans = objArr7;
                                str20 = str11;
                                length2 = i16;
                                f17 = f12;
                                str = str12;
                                str3 = str13;
                            }
                            str16 = "</span>";
                            int spanStart2 = spanned.getSpanStart(obj5);
                            int spanEnd2 = spanned.getSpanEnd(obj5);
                            if (l12 == null) {
                            }
                            i33++;
                            spans = objArr7;
                            str20 = str11;
                            length2 = i16;
                            f17 = f12;
                            str = str12;
                            str3 = str13;
                        }
                        str8 = str3;
                        str9 = str20;
                        str10 = str;
                        StringBuilder sb6 = new StringBuilder(spanned.length());
                        int i37 = 0;
                        int i38 = 0;
                        while (i37 < sparseArray.size()) {
                            int keyAt = sparseArray.keyAt(i37);
                            sb6.append(d.a(spanned.subSequence(i38, keyAt)));
                            d.c cVar3 = (d.c) sparseArray.get(keyAt);
                            Collections.sort(cVar3.f5394b, d.b.f5388f);
                            Iterator it2 = cVar3.f5394b.iterator();
                            while (it2.hasNext()) {
                                sb6.append(((d.b) it2.next()).f5392d);
                            }
                            ArrayList arrayList = cVar3.f5393a;
                            Collections.sort(arrayList, d.b.f5387e);
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                sb6.append(((d.b) it3.next()).f5391c);
                            }
                            i37++;
                            i38 = keyAt;
                        }
                        sb6.append(d.a(spanned.subSequence(i38, spanned.length())));
                        aVar2 = new d.a(sb6.toString(), hashMap2);
                        for (String str24 : hashMap.keySet()) {
                            String str25 = (String) hashMap.put(str24, (String) hashMap.get(str24));
                            if (str25 != null && !str25.equals(hashMap.get(str24))) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            g.i(z10);
                        }
                        Object[] objArr8 = new Object[14];
                        objArr8[0] = Integer.valueOf(i21);
                        objArr8[1] = str21;
                        objArr8[2] = Float.valueOf(f10);
                        objArr8[3] = str22;
                        objArr8[4] = l11;
                        objArr8[5] = str8;
                        objArr8[6] = str10;
                        objArr8[7] = obj3;
                        objArr8[8] = str7;
                        objArr8[9] = str6;
                        objArr8[10] = str5;
                        objArr8[11] = Integer.valueOf(i11);
                        objArr8[12] = Integer.valueOf(i13);
                        c2.a aVar5 = aVar;
                        f13 = aVar5.f7042y;
                        if (f13 != 0.0f) {
                            i18 = 1;
                            if (i28 != 2 && i28 != 1) {
                                str19 = "skewX";
                            } else {
                                str19 = "skewY";
                            }
                            str18 = y.l("%s(%.2fdeg)", str19, Float.valueOf(f13));
                        } else {
                            i18 = 1;
                            str18 = str4;
                        }
                        objArr8[13] = str18;
                        sb2 = sb3;
                        sb2.append(y.l("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr8));
                        Object[] objArr9 = new Object[i18];
                        objArr9[0] = "default_bg";
                        sb2.append(y.l("<span class='%s'>", objArr9));
                        String str26 = aVar2.f5385a;
                        alignment = aVar5.f7029c;
                        if (alignment != null) {
                            Object[] objArr10 = new Object[i18];
                            int i39 = a.f5402a[alignment.ordinal()];
                            i23 = 2;
                            if (i39 != i18) {
                                if (i39 == 2) {
                                    obj4 = "end";
                                } else {
                                    obj4 = "center";
                                }
                            } else {
                                obj4 = obj;
                            }
                            objArr10[0] = obj4;
                            sb2.append(y.l("<span style='display:inline-block; text-align:%s;'>", objArr10));
                            sb2.append(str26);
                            sb2.append("</span>");
                        } else {
                            sb2.append(str26);
                            i23 = 2;
                        }
                        sb2.append("</span></div>");
                        i21++;
                        i22 = 1;
                        i26 = 0;
                        fVar = this;
                        str20 = str9;
                    }
                } else {
                    aVar2 = new d.a("", o0.f35472i);
                    str4 = "";
                }
                str8 = str3;
                str9 = str20;
                str10 = str;
                aVar = aVar4;
                str7 = str2;
                obj3 = obj2;
                str6 = b9;
                str5 = K;
                while (r0.hasNext()) {
                }
                Object[] objArr82 = new Object[14];
                objArr82[0] = Integer.valueOf(i21);
                objArr82[1] = str21;
                objArr82[2] = Float.valueOf(f10);
                objArr82[3] = str22;
                objArr82[4] = l11;
                objArr82[5] = str8;
                objArr82[6] = str10;
                objArr82[7] = obj3;
                objArr82[8] = str7;
                objArr82[9] = str6;
                objArr82[10] = str5;
                objArr82[11] = Integer.valueOf(i11);
                objArr82[12] = Integer.valueOf(i13);
                c2.a aVar52 = aVar;
                f13 = aVar52.f7042y;
                if (f13 != 0.0f) {
                }
                objArr82[13] = str18;
                sb2 = sb3;
                sb2.append(y.l("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr82));
                Object[] objArr92 = new Object[i18];
                objArr92[0] = "default_bg";
                sb2.append(y.l("<span class='%s'>", objArr92));
                String str262 = aVar2.f5385a;
                alignment = aVar52.f7029c;
                if (alignment != null) {
                }
                sb2.append("</span></div>");
                i21++;
                i22 = 1;
                i26 = 0;
                fVar = this;
                str20 = str9;
            }
            i13 = i10;
            obj2 = "center";
            if (i28 == 1) {
            }
            String b92 = fVar.b(aVar4.f7039v, aVar4.f7040w);
            if (!aVar4.f7038t) {
            }
            String K2 = t.K(i14);
            String str212 = "left";
            String str222 = "top";
            if (i28 == 1) {
            }
            if (i28 == i15) {
            }
            str3 = "height";
            float f172 = getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = d.f5384a;
            StringBuilder sb32 = sb2;
            charSequence = aVar4.f7027a;
            if (charSequence == null) {
            }
            str8 = str3;
            str9 = str20;
            str10 = str;
            aVar = aVar4;
            str7 = str2;
            obj3 = obj2;
            str6 = b92;
            str5 = K2;
            while (r0.hasNext()) {
            }
            Object[] objArr822 = new Object[14];
            objArr822[0] = Integer.valueOf(i21);
            objArr822[1] = str212;
            objArr822[2] = Float.valueOf(f10);
            objArr822[3] = str222;
            objArr822[4] = l11;
            objArr822[5] = str8;
            objArr822[6] = str10;
            objArr822[7] = obj3;
            objArr822[8] = str7;
            objArr822[9] = str6;
            objArr822[10] = str5;
            objArr822[11] = Integer.valueOf(i11);
            objArr822[12] = Integer.valueOf(i13);
            c2.a aVar522 = aVar;
            f13 = aVar522.f7042y;
            if (f13 != 0.0f) {
            }
            objArr822[13] = str18;
            sb2 = sb32;
            sb2.append(y.l("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr822));
            Object[] objArr922 = new Object[i18];
            objArr922[0] = "default_bg";
            sb2.append(y.l("<span class='%s'>", objArr922));
            String str2622 = aVar2.f5385a;
            alignment = aVar522.f7029c;
            if (alignment != null) {
            }
            sb2.append("</span></div>");
            i21++;
            i22 = 1;
            i26 = 0;
            fVar = this;
            str20 = str9;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb7 = new StringBuilder("<html><head><style>");
        for (String str27 : hashMap.keySet()) {
            sb7.append(str27);
            sb7.append("{");
            sb7.append((String) hashMap.get(str27));
            sb7.append("}");
        }
        sb7.append("</style></head>");
        sb2.insert(0, sb7.toString());
        this.f5396b.loadData(Base64.encodeToString(sb2.toString().getBytes(wd.d.f34170c), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10 && !this.f5397c.isEmpty()) {
            c();
        }
    }
}
