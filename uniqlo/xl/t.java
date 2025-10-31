package xl;

import com.fastretailing.data.product.entity.ProductIds;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PDPBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<f> f36078a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<f> f36079b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<f> f36080c;

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends f {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f36081e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f36082f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36083g;

        @NotNull
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final String f36084i;

        /* renamed from: j, reason: collision with root package name */
        @NotNull
        public final String f36085j;

        /* renamed from: k, reason: collision with root package name */
        @NotNull
        public final String f36086k;

        /* renamed from: l, reason: collision with root package name */
        public final int f36087l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String link, @NotNull String gaCategory, @NotNull String gaLabel, @NotNull String imageUrl, @NotNull String title, @NotNull String description, @NotNull String head, int i10) {
            super(link, imageUrl, gaCategory, gaLabel);
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
            Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(head, "head");
            this.f36081e = link;
            this.f36082f = gaCategory;
            this.f36083g = gaLabel;
            this.h = imageUrl;
            this.f36084i = title;
            this.f36085j = description;
            this.f36086k = head;
            this.f36087l = i10;
        }

        @Override // xl.t.f
        @NotNull
        public final String a() {
            return this.f36082f;
        }

        @Override // xl.t.f
        @NotNull
        public final String b() {
            return this.f36083g;
        }

        @Override // xl.t.f
        @NotNull
        public final String c() {
            return this.h;
        }

        @Override // xl.t.f
        @NotNull
        public final String d() {
            return this.f36081e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f36081e, aVar.f36081e) && Intrinsics.a(this.f36082f, aVar.f36082f) && Intrinsics.a(this.f36083g, aVar.f36083g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f36084i, aVar.f36084i) && Intrinsics.a(this.f36085j, aVar.f36085j) && Intrinsics.a(this.f36086k, aVar.f36086k) && this.f36087l == aVar.f36087l) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f36087l) + a0.a.d(this.f36086k, a0.a.d(this.f36085j, a0.a.d(this.f36084i, a0.a.d(this.h, a0.a.d(this.f36083g, a0.a.d(this.f36082f, this.f36081e.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CmsImagePlusText(link=");
            sb2.append(this.f36081e);
            sb2.append(", gaCategory=");
            sb2.append(this.f36082f);
            sb2.append(", gaLabel=");
            sb2.append(this.f36083g);
            sb2.append(", imageUrl=");
            sb2.append(this.h);
            sb2.append(", title=");
            sb2.append(this.f36084i);
            sb2.append(", description=");
            sb2.append(this.f36085j);
            sb2.append(", head=");
            sb2.append(this.f36086k);
            sb2.append(", headColor=");
            return a0.f.k(sb2, this.f36087l, ")");
        }
    }

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends f {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f36088e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f36089f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36090g;

        @NotNull
        public final String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(str, str2, str3, str4);
            a0.a.t(str, "link", str2, "imageUrl", str3, "gaCategory", str4, "gaLabel");
            this.f36088e = str;
            this.f36089f = str2;
            this.f36090g = str3;
            this.h = str4;
        }

        @Override // xl.t.f
        @NotNull
        public final String a() {
            return this.f36090g;
        }

        @Override // xl.t.f
        @NotNull
        public final String b() {
            return this.h;
        }

        @Override // xl.t.f
        @NotNull
        public final String c() {
            return this.f36089f;
        }

        @Override // xl.t.f
        @NotNull
        public final String d() {
            return this.f36088e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f36088e, bVar.f36088e) && Intrinsics.a(this.f36089f, bVar.f36089f) && Intrinsics.a(this.f36090g, bVar.f36090g) && Intrinsics.a(this.h, bVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.h.hashCode() + a0.a.d(this.f36090g, a0.a.d(this.f36089f, this.f36088e.hashCode() * 31, 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CmsLink(link=");
            sb2.append(this.f36088e);
            sb2.append(", imageUrl=");
            sb2.append(this.f36089f);
            sb2.append(", gaCategory=");
            sb2.append(this.f36090g);
            sb2.append(", gaLabel=");
            return a0.a.n(sb2, this.h, ")");
        }
    }

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends f {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f36091e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f36092f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36093g;

        @NotNull
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        public final String f36094i;

        /* renamed from: j, reason: collision with root package name */
        public final ProductIds f36095j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, ProductIds productIds) {
            super("", "skip", str, "");
            a0.a.t("", "link", "skip", "imageUrl", str, "gaCategory", "", "gaLabel");
            this.f36091e = "";
            this.f36092f = "skip";
            this.f36093g = str;
            this.h = "";
            this.f36094i = str2;
            this.f36095j = productIds;
        }

        @Override // xl.t.f
        @NotNull
        public final String a() {
            return this.f36093g;
        }

        @Override // xl.t.f
        @NotNull
        public final String b() {
            return this.h;
        }

        @Override // xl.t.f
        @NotNull
        public final String c() {
            return this.f36092f;
        }

        @Override // xl.t.f
        @NotNull
        public final String d() {
            return this.f36091e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f36091e, cVar.f36091e) && Intrinsics.a(this.f36092f, cVar.f36092f) && Intrinsics.a(this.f36093g, cVar.f36093g) && Intrinsics.a(this.h, cVar.h) && Intrinsics.a(this.f36094i, cVar.f36094i) && Intrinsics.a(this.f36095j, cVar.f36095j)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int d5 = a0.a.d(this.h, a0.a.d(this.f36093g, a0.a.d(this.f36092f, this.f36091e.hashCode() * 31, 31), 31), 31);
            int i10 = 0;
            String str = this.f36094i;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (d5 + hashCode) * 31;
            ProductIds productIds = this.f36095j;
            if (productIds != null) {
                i10 = productIds.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public final String toString() {
            return "CmsProductCollection(link=" + this.f36091e + ", imageUrl=" + this.f36092f + ", gaCategory=" + this.f36093g + ", gaLabel=" + this.h + ", type=" + this.f36094i + ", productIds=" + this.f36095j + ")";
        }
    }

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends f {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f36096e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f36097f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36098g;

        @NotNull
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        public final String f36099i;

        /* renamed from: j, reason: collision with root package name */
        public final String f36100j;

        /* renamed from: k, reason: collision with root package name */
        public final String f36101k;

        /* renamed from: l, reason: collision with root package name */
        public final String f36102l;

        /* renamed from: m, reason: collision with root package name */
        public final String f36103m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            super("", "skip", str, str2);
            a0.a.t("", "link", "skip", "imageUrl", str, "gaCategory", str2, "gaLabel");
            this.f36096e = "";
            this.f36097f = "skip";
            this.f36098g = str;
            this.h = str2;
            this.f36099i = str3;
            this.f36100j = str4;
            this.f36101k = str5;
            this.f36102l = str6;
            this.f36103m = str7;
        }

        @Override // xl.t.f
        @NotNull
        public final String a() {
            return this.f36098g;
        }

        @Override // xl.t.f
        @NotNull
        public final String b() {
            return this.h;
        }

        @Override // xl.t.f
        @NotNull
        public final String c() {
            return this.f36097f;
        }

        @Override // xl.t.f
        @NotNull
        public final String d() {
            return this.f36096e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.a(this.f36096e, dVar.f36096e) && Intrinsics.a(this.f36097f, dVar.f36097f) && Intrinsics.a(this.f36098g, dVar.f36098g) && Intrinsics.a(this.h, dVar.h) && Intrinsics.a(this.f36099i, dVar.f36099i) && Intrinsics.a(this.f36100j, dVar.f36100j) && Intrinsics.a(this.f36101k, dVar.f36101k) && Intrinsics.a(this.f36102l, dVar.f36102l) && Intrinsics.a(this.f36103m, dVar.f36103m)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int d5 = a0.a.d(this.h, a0.a.d(this.f36098g, a0.a.d(this.f36097f, this.f36096e.hashCode() * 31, 31), 31), 31);
            int i10 = 0;
            String str = this.f36099i;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (d5 + hashCode) * 31;
            String str2 = this.f36100j;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f36101k;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f36102l;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str5 = this.f36103m;
            if (str5 != null) {
                i10 = str5.hashCode();
            }
            return i14 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CmsProductHeading(link=");
            sb2.append(this.f36096e);
            sb2.append(", imageUrl=");
            sb2.append(this.f36097f);
            sb2.append(", gaCategory=");
            sb2.append(this.f36098g);
            sb2.append(", gaLabel=");
            sb2.append(this.h);
            sb2.append(", title=");
            sb2.append(this.f36099i);
            sb2.append(", subTitle=");
            sb2.append(this.f36100j);
            sb2.append(", color=");
            sb2.append(this.f36101k);
            sb2.append(", htmlTag=");
            sb2.append(this.f36102l);
            sb2.append(", align=");
            return a0.a.n(sb2, this.f36103m, ")");
        }
    }

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends f {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f36104e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f36105f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36106g;

        @NotNull
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final String f36107i;

        /* renamed from: j, reason: collision with root package name */
        public final int f36108j;

        /* renamed from: k, reason: collision with root package name */
        public final int f36109k;

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        public final p1 f36110l;

        /* renamed from: m, reason: collision with root package name */
        public final boolean f36111m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String link, @NotNull String gaCategory, @NotNull String gaLabel, @NotNull String message, int i10, int i11, @NotNull p1 variant, boolean z10) {
            super(link, "", gaCategory, gaLabel);
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter("", "imageUrl");
            Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
            Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(variant, "variant");
            this.f36104e = link;
            this.f36105f = "";
            this.f36106g = gaCategory;
            this.h = gaLabel;
            this.f36107i = message;
            this.f36108j = i10;
            this.f36109k = i11;
            this.f36110l = variant;
            this.f36111m = z10;
        }

        @Override // xl.t.f
        @NotNull
        public final String a() {
            return this.f36106g;
        }

        @Override // xl.t.f
        @NotNull
        public final String b() {
            return this.h;
        }

        @Override // xl.t.f
        @NotNull
        public final String c() {
            return this.f36105f;
        }

        @Override // xl.t.f
        @NotNull
        public final String d() {
            return this.f36104e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.a(this.f36104e, eVar.f36104e) && Intrinsics.a(this.f36105f, eVar.f36105f) && Intrinsics.a(this.f36106g, eVar.f36106g) && Intrinsics.a(this.h, eVar.h) && Intrinsics.a(this.f36107i, eVar.f36107i) && this.f36108j == eVar.f36108j && this.f36109k == eVar.f36109k && this.f36110l == eVar.f36110l && this.f36111m == eVar.f36111m) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f36111m) + ((this.f36110l.hashCode() + ag.x.c(this.f36109k, ag.x.c(this.f36108j, a0.a.d(this.f36107i, a0.a.d(this.h, a0.a.d(this.f36106g, a0.a.d(this.f36105f, this.f36104e.hashCode() * 31, 31), 31), 31), 31), 31), 31)) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CmsTicker(link=");
            sb2.append(this.f36104e);
            sb2.append(", imageUrl=");
            sb2.append(this.f36105f);
            sb2.append(", gaCategory=");
            sb2.append(this.f36106g);
            sb2.append(", gaLabel=");
            sb2.append(this.h);
            sb2.append(", message=");
            sb2.append(this.f36107i);
            sb2.append(", tickerColor=");
            sb2.append(this.f36108j);
            sb2.append(", tickerTextColor=");
            sb2.append(this.f36109k);
            sb2.append(", variant=");
            sb2.append(this.f36110l);
            sb2.append(", closable=");
            return a0.f.m(sb2, this.f36111m, ")");
        }
    }

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f36112a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f36113b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f36114c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f36115d;

        public f(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            a0.a.t(str, "link", str2, "imageUrl", str3, "gaCategory", str4, "gaLabel");
            this.f36112a = str;
            this.f36113b = str2;
            this.f36114c = str3;
            this.f36115d = str4;
        }

        @NotNull
        public String a() {
            return this.f36114c;
        }

        @NotNull
        public String b() {
            return this.f36115d;
        }

        @NotNull
        public String c() {
            return this.f36113b;
        }

        @NotNull
        public String d() {
            return this.f36112a;
        }
    }

    public t() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (Intrinsics.a(this.f36078a, tVar.f36078a) && Intrinsics.a(this.f36079b, tVar.f36079b) && Intrinsics.a(this.f36080c, tVar.f36080c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36080c.hashCode() + a2.p.c(this.f36079b, this.f36078a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PDPBannerBusinessModel(header=");
        sb2.append(this.f36078a);
        sb2.append(", content=");
        sb2.append(this.f36079b);
        sb2.append(", footer=");
        return androidx.activity.b.i(sb2, this.f36080c, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@NotNull List<? extends f> header, @NotNull List<? extends f> content, @NotNull List<? extends f> footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.f36078a = header;
        this.f36079b = content;
        this.f36080c = footer;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t(int i10) {
        this(r1, r1, r1);
        zr.b0 b0Var = zr.b0.f39229a;
    }
}
