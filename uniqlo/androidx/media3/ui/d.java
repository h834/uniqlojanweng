package androidx.media3.ui;

import android.text.Html;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: SpannedToHtmlConverter.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f5384a = Pattern.compile("(&#13;)?&#10;");

    /* compiled from: SpannedToHtmlConverter.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f5385a;

        /* renamed from: b, reason: collision with root package name */
        public final Map<String, String> f5386b;

        public a(String str, Map map) {
            this.f5385a = str;
            this.f5386b = map;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: e, reason: collision with root package name */
        public static final w2.b f5387e = new w2.b(3);

        /* renamed from: f, reason: collision with root package name */
        public static final w2.d f5388f = new w2.d(3);

        /* renamed from: a, reason: collision with root package name */
        public final int f5389a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5390b;

        /* renamed from: c, reason: collision with root package name */
        public final String f5391c;

        /* renamed from: d, reason: collision with root package name */
        public final String f5392d;

        public b(int i10, int i11, String str, String str2) {
            this.f5389a = i10;
            this.f5390b = i11;
            this.f5391c = str;
            this.f5392d = str2;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f5393a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f5394b = new ArrayList();
    }

    public static String a(CharSequence charSequence) {
        return f5384a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
