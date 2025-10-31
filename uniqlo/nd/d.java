package nd;

import aj.t;
import android.R;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import e6.s;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public class d implements yq.j, dagger.android.a, lh.m, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static p f24368a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f24369b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f24370c = {R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState, com.uniqlo.sg.catalogue.R.attr.disableDependentsState, com.uniqlo.sg.catalogue.R.attr.summaryOff, com.uniqlo.sg.catalogue.R.attr.summaryOn};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f24371d = {R.attr.dialogTitle, R.attr.dialogMessage, R.attr.dialogIcon, R.attr.positiveButtonText, R.attr.negativeButtonText, R.attr.dialogLayout, com.uniqlo.sg.catalogue.R.attr.dialogIcon, com.uniqlo.sg.catalogue.R.attr.dialogLayout, com.uniqlo.sg.catalogue.R.attr.dialogMessage, com.uniqlo.sg.catalogue.R.attr.dialogTitle, com.uniqlo.sg.catalogue.R.attr.negativeButtonText, com.uniqlo.sg.catalogue.R.attr.positiveButtonText};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f24372e = {com.uniqlo.sg.catalogue.R.attr.useSimpleSummaryProvider};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f24373f = {R.attr.entries, R.attr.entryValues, com.uniqlo.sg.catalogue.R.attr.entries, com.uniqlo.sg.catalogue.R.attr.entryValues, com.uniqlo.sg.catalogue.R.attr.useSimpleSummaryProvider};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f24374i = {R.attr.entries, R.attr.entryValues, com.uniqlo.sg.catalogue.R.attr.entries, com.uniqlo.sg.catalogue.R.attr.entryValues};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f24375p = {R.attr.icon, R.attr.persistent, R.attr.enabled, R.attr.layout, R.attr.title, R.attr.selectable, R.attr.key, R.attr.summary, R.attr.order, R.attr.widgetLayout, R.attr.dependency, R.attr.defaultValue, R.attr.shouldDisableView, R.attr.fragment, R.attr.singleLineTitle, R.attr.iconSpaceReserved, com.uniqlo.sg.catalogue.R.attr.allowDividerAbove, com.uniqlo.sg.catalogue.R.attr.allowDividerBelow, com.uniqlo.sg.catalogue.R.attr.defaultValue, com.uniqlo.sg.catalogue.R.attr.dependency, com.uniqlo.sg.catalogue.R.attr.enableCopying, com.uniqlo.sg.catalogue.R.attr.enabled, com.uniqlo.sg.catalogue.R.attr.fragment, com.uniqlo.sg.catalogue.R.attr.icon, com.uniqlo.sg.catalogue.R.attr.iconSpaceReserved, com.uniqlo.sg.catalogue.R.attr.isPreferenceVisible, com.uniqlo.sg.catalogue.R.attr.key, com.uniqlo.sg.catalogue.R.attr.layout, com.uniqlo.sg.catalogue.R.attr.order, com.uniqlo.sg.catalogue.R.attr.persistent, com.uniqlo.sg.catalogue.R.attr.selectable, com.uniqlo.sg.catalogue.R.attr.shouldDisableView, com.uniqlo.sg.catalogue.R.attr.singleLineTitle, com.uniqlo.sg.catalogue.R.attr.summary, com.uniqlo.sg.catalogue.R.attr.title, com.uniqlo.sg.catalogue.R.attr.widgetLayout};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f24376q = {R.attr.orderingFromXml, com.uniqlo.sg.catalogue.R.attr.initialExpandedChildrenCount, com.uniqlo.sg.catalogue.R.attr.orderingFromXml};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f24377r = {R.attr.maxWidth, R.attr.maxHeight, com.uniqlo.sg.catalogue.R.attr.maxHeight, com.uniqlo.sg.catalogue.R.attr.maxWidth};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f24378s = {R.attr.layout, R.attr.max, com.uniqlo.sg.catalogue.R.attr.adjustable, com.uniqlo.sg.catalogue.R.attr.min, com.uniqlo.sg.catalogue.R.attr.seekBarIncrement, com.uniqlo.sg.catalogue.R.attr.showSeekBarValue, com.uniqlo.sg.catalogue.R.attr.updatesContinuously};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f24379t = {R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState, R.attr.switchTextOn, R.attr.switchTextOff, com.uniqlo.sg.catalogue.R.attr.disableDependentsState, com.uniqlo.sg.catalogue.R.attr.summaryOff, com.uniqlo.sg.catalogue.R.attr.summaryOn, com.uniqlo.sg.catalogue.R.attr.switchTextOff, com.uniqlo.sg.catalogue.R.attr.switchTextOn};
    public static final int[] u = {R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState, R.attr.switchTextOn, R.attr.switchTextOff, com.uniqlo.sg.catalogue.R.attr.disableDependentsState, com.uniqlo.sg.catalogue.R.attr.summaryOff, com.uniqlo.sg.catalogue.R.attr.summaryOn, com.uniqlo.sg.catalogue.R.attr.switchTextOff, com.uniqlo.sg.catalogue.R.attr.switchTextOn};

    /* renamed from: v, reason: collision with root package name */
    public static final d f24380v = new d();

    /* renamed from: w, reason: collision with root package name */
    public static final d f24381w = new d();

    public /* synthetic */ d() {
    }

    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null) {
            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                return true;
            }
            return false;
        }
        if (bundle2 == null) {
            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                return true;
            }
            return false;
        }
        if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
            return true;
        }
        return false;
    }

    public static String d(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        boolean z10;
        if (xmlPullParser.getEventType() == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && xmlPullParser.getName().equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean g(Uri uri) {
        if (uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    public static boolean h(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean i(XmlPullParser xmlPullParser, String str) {
        if (h(xmlPullParser) && xmlPullParser.getName().equals(str)) {
            return true;
        }
        return false;
    }

    public static a6.a j(f6.d dVar, u5.c cVar) {
        return new a6.a(0, e6.o.a(1.0f, cVar, e6.e.f12519a, dVar));
    }

    public static a6.b k(f6.c cVar, u5.c cVar2, boolean z10) {
        float f10;
        if (z10) {
            f10 = g6.g.c();
        } else {
            f10 = 1.0f;
        }
        return new a6.b(e6.o.a(f10, cVar2, a7.g.f347e, cVar));
    }

    public static a6.d l(f6.d dVar, u5.c cVar) {
        return new a6.d(0, e6.o.a(1.0f, cVar, t.f1121i, dVar));
    }

    public static a6.e m(f6.d dVar, u5.c cVar) {
        return new a6.e(e6.o.a(g6.g.c(), cVar, s.f12546a, dVar));
    }

    public static String p(String str, String[] strArr, String[] strArr2) {
        boolean equals;
        int min = Math.min(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < min; i10++) {
            String str2 = strArr[i10];
            if (str == null && str2 == null) {
                equals = true;
            } else if (str == null) {
                equals = false;
            } else {
                equals = str.equals(str2);
            }
            if (equals) {
                return strArr2[i10];
            }
        }
        return null;
    }

    @Override // yq.j
    public Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        return pair.f21784a;
    }

    public boolean b(int i10) {
        if (4 > i10 && !Log.isLoggable("FirebaseCrashlytics", i10)) {
            return false;
        }
        return true;
    }

    public void c(String str) {
        if (b(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    public void n(String str) {
        if (b(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void o(String str, Exception exc) {
        if (b(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.k
    public boolean test(Object obj) {
        boolean z10;
        yr.l it = (yr.l) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.f37747a).booleanValue()) {
            return false;
        }
        if (((CharSequence) it.f37748b).length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @Override // lh.m
    public Object w() {
        return new ConcurrentSkipListMap();
    }

    public /* synthetic */ d(androidx.media3.exoplayer.hls.playlist.d dVar) {
        new androidx.media3.exoplayer.hls.playlist.b(dVar.f25543a, dVar.f25544b, dVar.f4787e, dVar.f4788f, dVar.f4789g, dVar.h, dVar.f4790i, dVar.f4791j, dVar.f4792k, dVar.f25545c, dVar.f4793l, dVar.f4794m);
    }
}
