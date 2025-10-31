package v0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: ContentInfoCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final e f32832a;

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class a implements b {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo.Builder f32833a;

        public a(@NonNull ClipData clipData, int i10) {
            this.f32833a = new ContentInfo.Builder(clipData, i10);
        }

        @Override // v0.c.b
        public final void a(Uri uri) {
            this.f32833a.setLinkUri(uri);
        }

        @Override // v0.c.b
        public final void b(int i10) {
            this.f32833a.setFlags(i10);
        }

        @Override // v0.c.b
        @NonNull
        public final c build() {
            ContentInfo build;
            build = this.f32833a.build();
            return new c(new d(build));
        }

        @Override // v0.c.b
        public final void setExtras(Bundle bundle) {
            this.f32833a.setExtras(bundle);
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(Uri uri);

        void b(int i10);

        @NonNull
        c build();

        void setExtras(Bundle bundle);
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: v0.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0463c implements b {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final ClipData f32834a;

        /* renamed from: b, reason: collision with root package name */
        public final int f32835b;

        /* renamed from: c, reason: collision with root package name */
        public int f32836c;

        /* renamed from: d, reason: collision with root package name */
        public Uri f32837d;

        /* renamed from: e, reason: collision with root package name */
        public Bundle f32838e;

        public C0463c(@NonNull ClipData clipData, int i10) {
            this.f32834a = clipData;
            this.f32835b = i10;
        }

        @Override // v0.c.b
        public final void a(Uri uri) {
            this.f32837d = uri;
        }

        @Override // v0.c.b
        public final void b(int i10) {
            this.f32836c = i10;
        }

        @Override // v0.c.b
        @NonNull
        public final c build() {
            return new c(new f(this));
        }

        @Override // v0.c.b
        public final void setExtras(Bundle bundle) {
            this.f32838e = bundle;
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class d implements e {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo f32839a;

        public d(@NonNull ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f32839a = contentInfo;
        }

        @Override // v0.c.e
        public final int a() {
            int source;
            source = this.f32839a.getSource();
            return source;
        }

        @Override // v0.c.e
        @NonNull
        public final ClipData b() {
            ClipData clip;
            clip = this.f32839a.getClip();
            return clip;
        }

        @Override // v0.c.e
        public final int c() {
            int flags;
            flags = this.f32839a.getFlags();
            return flags;
        }

        @Override // v0.c.e
        @NonNull
        public final ContentInfo d() {
            return this.f32839a;
        }

        @NonNull
        public final String toString() {
            return "ContentInfoCompat{" + this.f32839a + "}";
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public interface e {
        int a();

        @NonNull
        ClipData b();

        int c();

        ContentInfo d();
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class f implements e {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final ClipData f32840a;

        /* renamed from: b, reason: collision with root package name */
        public final int f32841b;

        /* renamed from: c, reason: collision with root package name */
        public final int f32842c;

        /* renamed from: d, reason: collision with root package name */
        public final Uri f32843d;

        /* renamed from: e, reason: collision with root package name */
        public final Bundle f32844e;

        public f(C0463c c0463c) {
            ClipData clipData = c0463c.f32834a;
            clipData.getClass();
            this.f32840a = clipData;
            int i10 = c0463c.f32835b;
            if (i10 >= 0) {
                if (i10 <= 5) {
                    this.f32841b = i10;
                    int i11 = c0463c.f32836c;
                    if ((i11 & 1) == i11) {
                        this.f32842c = i11;
                        this.f32843d = c0463c.f32837d;
                        this.f32844e = c0463c.f32838e;
                        return;
                    } else {
                        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
                    }
                }
                throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 5));
            }
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 5));
        }

        @Override // v0.c.e
        public final int a() {
            return this.f32841b;
        }

        @Override // v0.c.e
        @NonNull
        public final ClipData b() {
            return this.f32840a;
        }

        @Override // v0.c.e
        public final int c() {
            return this.f32842c;
        }

        @Override // v0.c.e
        public final ContentInfo d() {
            return null;
        }

        @NonNull
        public final String toString() {
            String str;
            String valueOf;
            String str2;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f32840a.getDescription());
            sb2.append(", source=");
            int i10 = this.f32841b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                if (i10 != 5) {
                                    str = String.valueOf(i10);
                                } else {
                                    str = "SOURCE_PROCESS_TEXT";
                                }
                            } else {
                                str = "SOURCE_AUTOFILL";
                            }
                        } else {
                            str = "SOURCE_DRAG_AND_DROP";
                        }
                    } else {
                        str = "SOURCE_INPUT_METHOD";
                    }
                } else {
                    str = "SOURCE_CLIPBOARD";
                }
            } else {
                str = "SOURCE_APP";
            }
            sb2.append(str);
            sb2.append(", flags=");
            int i11 = this.f32842c;
            if ((i11 & 1) != 0) {
                valueOf = "FLAG_CONVERT_TO_PLAIN_TEXT";
            } else {
                valueOf = String.valueOf(i11);
            }
            sb2.append(valueOf);
            String str3 = "";
            Uri uri = this.f32843d;
            if (uri == null) {
                str2 = "";
            } else {
                str2 = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb2.append(str2);
            if (this.f32844e != null) {
                str3 = ", hasExtras";
            }
            return a0.a.n(sb2, str3, "}");
        }
    }

    public c(@NonNull e eVar) {
        this.f32832a = eVar;
    }

    @NonNull
    public final String toString() {
        return this.f32832a.toString();
    }
}
