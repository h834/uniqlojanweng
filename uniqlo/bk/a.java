package bk;

import a2.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: NewCategoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f6836a;

    /* compiled from: NewCategoryBusinessModel.kt */
    /* renamed from: bk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0076a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f6837a;

        /* renamed from: b, reason: collision with root package name */
        public final String f6838b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final m f6839c;

        /* renamed from: d, reason: collision with root package name */
        public final String f6840d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final b f6841e;

        public C0076a(@NotNull String name, String str, @NotNull m destination, String str2, @NotNull b key) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f6837a = name;
            this.f6838b = str;
            this.f6839c = destination;
            this.f6840d = str2;
            this.f6841e = key;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0076a)) {
                return false;
            }
            C0076a c0076a = (C0076a) obj;
            if (Intrinsics.a(this.f6837a, c0076a.f6837a) && Intrinsics.a(this.f6838b, c0076a.f6838b) && Intrinsics.a(this.f6839c, c0076a.f6839c) && Intrinsics.a(this.f6840d, c0076a.f6840d) && Intrinsics.a(this.f6841e, c0076a.f6841e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = this.f6837a.hashCode() * 31;
            int i10 = 0;
            String str = this.f6838b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode3 = (this.f6839c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
            String str2 = this.f6840d;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return this.f6841e.hashCode() + ((hashCode3 + i10) * 31);
        }

        @NotNull
        public final String toString() {
            return "ChildItem(name=" + this.f6837a + ", imageUrl=" + this.f6838b + ", destination=" + this.f6839c + ", parentItemName=" + this.f6840d + ", key=" + this.f6841e + ")";
        }
    }

    /* compiled from: NewCategoryBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f6842a;

        /* renamed from: b, reason: collision with root package name */
        public final String f6843b;

        /* renamed from: c, reason: collision with root package name */
        public final String f6844c;

        public b(String str, String str2, String str3) {
            this.f6842a = str;
            this.f6843b = str2;
            this.f6844c = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f6842a, bVar.f6842a) && Intrinsics.a(this.f6843b, bVar.f6843b) && Intrinsics.a(this.f6844c, bVar.f6844c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int i10 = 0;
            String str = this.f6842a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f6843b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f6844c;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Key(genderKey=");
            sb2.append(this.f6842a);
            sb2.append(", classKey=");
            sb2.append(this.f6843b);
            sb2.append(", categoryKey=");
            return a0.a.n(sb2, this.f6844c, ")");
        }
    }

    /* compiled from: NewCategoryBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f6845a;

        /* renamed from: b, reason: collision with root package name */
        public final String f6846b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<C0076a> f6847c;

        /* renamed from: d, reason: collision with root package name */
        public final m f6848d;

        public c(@NotNull String name, String str, @NotNull List<C0076a> childItems, m mVar) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(childItems, "childItems");
            this.f6845a = name;
            this.f6846b = str;
            this.f6847c = childItems;
            this.f6848d = mVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f6845a, cVar.f6845a) && Intrinsics.a(this.f6846b, cVar.f6846b) && Intrinsics.a(this.f6847c, cVar.f6847c) && Intrinsics.a(this.f6848d, cVar.f6848d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = this.f6845a.hashCode() * 31;
            int i10 = 0;
            String str = this.f6846b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int c10 = p.c(this.f6847c, (hashCode2 + hashCode) * 31, 31);
            m mVar = this.f6848d;
            if (mVar != null) {
                i10 = mVar.hashCode();
            }
            return c10 + i10;
        }

        @NotNull
        public final String toString() {
            return "ParentItem(name=" + this.f6845a + ", classKey=" + this.f6846b + ", childItems=" + this.f6847c + ", destination=" + this.f6848d + ")";
        }
    }

    public a(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f6836a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f6836a, ((a) obj).f6836a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6836a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("NewCategoryBusinessModel(items="), this.f6836a, ")");
    }
}
