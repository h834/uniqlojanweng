package androidx.media3.datasource;

import ac.g;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.a;
import androidx.media3.datasource.c;
import d2.k;
import d2.y;
import e2.d;
import e2.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultDataSource.java */
/* loaded from: classes.dex */
public final class b implements androidx.media3.datasource.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4359a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4360b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.datasource.a f4361c;

    /* renamed from: d, reason: collision with root package name */
    public FileDataSource f4362d;

    /* renamed from: e, reason: collision with root package name */
    public AssetDataSource f4363e;

    /* renamed from: f, reason: collision with root package name */
    public ContentDataSource f4364f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.media3.datasource.a f4365g;
    public UdpDataSource h;

    /* renamed from: i, reason: collision with root package name */
    public e2.b f4366i;

    /* renamed from: j, reason: collision with root package name */
    public RawResourceDataSource f4367j;

    /* renamed from: k, reason: collision with root package name */
    public androidx.media3.datasource.a f4368k;

    /* compiled from: DefaultDataSource.java */
    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0040a {

        /* renamed from: a, reason: collision with root package name */
        public final Context f4369a;

        /* renamed from: b, reason: collision with root package name */
        public final a.InterfaceC0040a f4370b;

        public a(Context context) {
            c.a aVar = new c.a();
            this.f4369a = context.getApplicationContext();
            this.f4370b = aVar;
        }

        @Override // androidx.media3.datasource.a.InterfaceC0040a
        public final androidx.media3.datasource.a a() {
            return new b(this.f4369a, this.f4370b.a());
        }
    }

    public b(Context context, androidx.media3.datasource.a aVar) {
        this.f4359a = context.getApplicationContext();
        aVar.getClass();
        this.f4361c = aVar;
        this.f4360b = new ArrayList();
    }

    public static void o(androidx.media3.datasource.a aVar, i iVar) {
        if (aVar != null) {
            aVar.m(iVar);
        }
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        boolean z10;
        boolean z11 = true;
        if (this.f4368k == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        String scheme = dVar.f12412a.getScheme();
        int i10 = y.f11361a;
        Uri uri = dVar.f12412a;
        String scheme2 = uri.getScheme();
        if (!TextUtils.isEmpty(scheme2) && !"file".equals(scheme2)) {
            z11 = false;
        }
        Context context = this.f4359a;
        if (z11) {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.f4363e == null) {
                    AssetDataSource assetDataSource = new AssetDataSource(context);
                    this.f4363e = assetDataSource;
                    n(assetDataSource);
                }
                this.f4368k = this.f4363e;
            } else {
                if (this.f4362d == null) {
                    FileDataSource fileDataSource = new FileDataSource();
                    this.f4362d = fileDataSource;
                    n(fileDataSource);
                }
                this.f4368k = this.f4362d;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f4363e == null) {
                AssetDataSource assetDataSource2 = new AssetDataSource(context);
                this.f4363e = assetDataSource2;
                n(assetDataSource2);
            }
            this.f4368k = this.f4363e;
        } else if ("content".equals(scheme)) {
            if (this.f4364f == null) {
                ContentDataSource contentDataSource = new ContentDataSource(context);
                this.f4364f = contentDataSource;
                n(contentDataSource);
            }
            this.f4368k = this.f4364f;
        } else {
            boolean equals = "rtmp".equals(scheme);
            androidx.media3.datasource.a aVar = this.f4361c;
            if (equals) {
                if (this.f4365g == null) {
                    try {
                        androidx.media3.datasource.a aVar2 = (androidx.media3.datasource.a) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                        this.f4365g = aVar2;
                        n(aVar2);
                    } catch (ClassNotFoundException unused) {
                        k.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating RTMP extension", e10);
                    }
                    if (this.f4365g == null) {
                        this.f4365g = aVar;
                    }
                }
                this.f4368k = this.f4365g;
            } else if ("udp".equals(scheme)) {
                if (this.h == null) {
                    UdpDataSource udpDataSource = new UdpDataSource();
                    this.h = udpDataSource;
                    n(udpDataSource);
                }
                this.f4368k = this.h;
            } else if ("data".equals(scheme)) {
                if (this.f4366i == null) {
                    e2.b bVar = new e2.b();
                    this.f4366i = bVar;
                    n(bVar);
                }
                this.f4368k = this.f4366i;
            } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                this.f4368k = aVar;
            } else {
                if (this.f4367j == null) {
                    RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(context);
                    this.f4367j = rawResourceDataSource;
                    n(rawResourceDataSource);
                }
                this.f4368k = this.f4367j;
            }
        }
        return this.f4368k.a(dVar);
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        androidx.media3.datasource.a aVar = this.f4368k;
        if (aVar == null) {
            return Collections.emptyMap();
        }
        return aVar.b();
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        androidx.media3.datasource.a aVar = this.f4368k;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.f4368k = null;
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        androidx.media3.datasource.a aVar = this.f4368k;
        if (aVar == null) {
            return null;
        }
        return aVar.getUri();
    }

    @Override // androidx.media3.datasource.a
    public final void m(i iVar) {
        iVar.getClass();
        this.f4361c.m(iVar);
        this.f4360b.add(iVar);
        o(this.f4362d, iVar);
        o(this.f4363e, iVar);
        o(this.f4364f, iVar);
        o(this.f4365g, iVar);
        o(this.h, iVar);
        o(this.f4366i, iVar);
        o(this.f4367j, iVar);
    }

    public final void n(androidx.media3.datasource.a aVar) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f4360b;
            if (i10 < arrayList.size()) {
                aVar.m((i) arrayList.get(i10));
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        androidx.media3.datasource.a aVar = this.f4368k;
        aVar.getClass();
        return aVar.read(bArr, i10, i11);
    }
}
