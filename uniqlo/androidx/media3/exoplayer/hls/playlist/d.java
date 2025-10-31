package androidx.media3.exoplayer.hls.playlist;

import a2.o;
import android.net.Uri;
import androidx.media3.common.g;
import androidx.media3.common.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: HlsMultivariantPlaylist.java */
/* loaded from: classes.dex */
public class d extends o2.c {

    /* renamed from: n, reason: collision with root package name */
    public static final d f4785n = new d("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: d, reason: collision with root package name */
    public final List<Uri> f4786d;

    /* renamed from: e, reason: collision with root package name */
    public final List<b> f4787e;

    /* renamed from: f, reason: collision with root package name */
    public final List<a> f4788f;

    /* renamed from: g, reason: collision with root package name */
    public final List<a> f4789g;
    public final List<a> h;

    /* renamed from: i, reason: collision with root package name */
    public final List<a> f4790i;

    /* renamed from: j, reason: collision with root package name */
    public final i f4791j;

    /* renamed from: k, reason: collision with root package name */
    public final List<i> f4792k;

    /* renamed from: l, reason: collision with root package name */
    public final Map<String, String> f4793l;

    /* renamed from: m, reason: collision with root package name */
    public final List<g> f4794m;

    /* compiled from: HlsMultivariantPlaylist.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4795a;

        /* renamed from: b, reason: collision with root package name */
        public final i f4796b;

        /* renamed from: c, reason: collision with root package name */
        public final String f4797c;

        public a(Uri uri, i iVar, String str) {
            this.f4795a = uri;
            this.f4796b = iVar;
            this.f4797c = str;
        }
    }

    /* compiled from: HlsMultivariantPlaylist.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4798a;

        /* renamed from: b, reason: collision with root package name */
        public final i f4799b;

        /* renamed from: c, reason: collision with root package name */
        public final String f4800c;

        /* renamed from: d, reason: collision with root package name */
        public final String f4801d;

        /* renamed from: e, reason: collision with root package name */
        public final String f4802e;

        /* renamed from: f, reason: collision with root package name */
        public final String f4803f;

        public b(Uri uri, i iVar, String str, String str2, String str3, String str4) {
            this.f4798a = uri;
            this.f4799b = iVar;
            this.f4800c = str;
            this.f4801d = str2;
            this.f4802e = str3;
            this.f4803f = str4;
        }
    }

    public d(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, i iVar, List<i> list7, boolean z10, Map<String, String> map, List<g> list8) {
        super(str, list, z10);
        List<i> list9;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Uri uri = list2.get(i10).f4798a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.f4786d = Collections.unmodifiableList(arrayList);
        this.f4787e = Collections.unmodifiableList(list2);
        this.f4788f = Collections.unmodifiableList(list3);
        this.f4789g = Collections.unmodifiableList(list4);
        this.h = Collections.unmodifiableList(list5);
        this.f4790i = Collections.unmodifiableList(list6);
        this.f4791j = iVar;
        if (list7 != null) {
            list9 = Collections.unmodifiableList(list7);
        } else {
            list9 = null;
        }
        this.f4792k = list9;
        this.f4793l = Collections.unmodifiableMap(map);
        this.f4794m = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f4795a;
            if (uri != null && !arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(int i10, List list, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 < list2.size()) {
                    o oVar = (o) list2.get(i12);
                    if (oVar.f166b == i10 && oVar.f167c == i11) {
                        arrayList.add(obj);
                        break;
                    }
                    i12++;
                }
            }
        }
        return arrayList;
    }

    @Override // r2.b
    public final o2.c a(List list) {
        return new d(this.f25543a, this.f25544b, c(0, this.f4787e, list), Collections.emptyList(), c(1, this.f4789g, list), c(2, this.h, list), Collections.emptyList(), this.f4791j, this.f4792k, this.f25545c, this.f4793l, this.f4794m);
    }
}
