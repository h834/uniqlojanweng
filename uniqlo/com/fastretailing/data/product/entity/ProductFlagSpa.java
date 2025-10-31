package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductFlagSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductFlagSpa {

    @b("priceFlags")
    @NotNull
    private final List<Component> priceFlags;

    @b("productFlags")
    @NotNull
    private final List<Component> productFlags;

    /* compiled from: ProductFlagSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Component {

        @b("code")
        @NotNull
        private final String code;

        @b("flagColor")
        private final String flagColor;

        /* renamed from: id, reason: collision with root package name */
        @b("id")
        private final int f8013id;

        @b("name")
        @NotNull
        private final String name;

        @b("type")
        @NotNull
        private final String type;

        public Component(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3, String str4) {
            x.l(str, "code", str2, "name", str3, "type");
            this.code = str;
            this.f8013id = i10;
            this.name = str2;
            this.type = str3;
            this.flagColor = str4;
        }

        public static /* synthetic */ Component copy$default(Component component, String str, int i10, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = component.code;
            }
            if ((i11 & 2) != 0) {
                i10 = component.f8013id;
            }
            int i12 = i10;
            if ((i11 & 4) != 0) {
                str2 = component.name;
            }
            String str5 = str2;
            if ((i11 & 8) != 0) {
                str3 = component.type;
            }
            String str6 = str3;
            if ((i11 & 16) != 0) {
                str4 = component.flagColor;
            }
            return component.copy(str, i12, str5, str6, str4);
        }

        @NotNull
        public final String component1() {
            return this.code;
        }

        public final int component2() {
            return this.f8013id;
        }

        @NotNull
        public final String component3() {
            return this.name;
        }

        @NotNull
        public final String component4() {
            return this.type;
        }

        public final String component5() {
            return this.flagColor;
        }

        @NotNull
        public final Component copy(@NotNull String code, int i10, @NotNull String name, @NotNull String type, String str) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Component(code, i10, name, type, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Component)) {
                return false;
            }
            Component component = (Component) obj;
            if (Intrinsics.a(this.code, component.code) && this.f8013id == component.f8013id && Intrinsics.a(this.name, component.name) && Intrinsics.a(this.type, component.type) && Intrinsics.a(this.flagColor, component.flagColor)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        public final String getFlagColor() {
            return this.flagColor;
        }

        public final int getId() {
            return this.f8013id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int hashCode;
            int d5 = a.d(this.type, a.d(this.name, x.c(this.f8013id, this.code.hashCode() * 31, 31), 31), 31);
            String str = this.flagColor;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            return d5 + hashCode;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Component(code=");
            sb2.append(this.code);
            sb2.append(", id=");
            sb2.append(this.f8013id);
            sb2.append(", name=");
            sb2.append(this.name);
            sb2.append(", type=");
            sb2.append(this.type);
            sb2.append(", flagColor=");
            return androidx.activity.b.h(sb2, this.flagColor, ')');
        }
    }

    public ProductFlagSpa(@NotNull List<Component> productFlags, @NotNull List<Component> priceFlags) {
        Intrinsics.checkNotNullParameter(productFlags, "productFlags");
        Intrinsics.checkNotNullParameter(priceFlags, "priceFlags");
        this.productFlags = productFlags;
        this.priceFlags = priceFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductFlagSpa copy$default(ProductFlagSpa productFlagSpa, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productFlagSpa.productFlags;
        }
        if ((i10 & 2) != 0) {
            list2 = productFlagSpa.priceFlags;
        }
        return productFlagSpa.copy(list, list2);
    }

    @NotNull
    public final List<Component> component1() {
        return this.productFlags;
    }

    @NotNull
    public final List<Component> component2() {
        return this.priceFlags;
    }

    @NotNull
    public final ProductFlagSpa copy(@NotNull List<Component> productFlags, @NotNull List<Component> priceFlags) {
        Intrinsics.checkNotNullParameter(productFlags, "productFlags");
        Intrinsics.checkNotNullParameter(priceFlags, "priceFlags");
        return new ProductFlagSpa(productFlags, priceFlags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFlagSpa)) {
            return false;
        }
        ProductFlagSpa productFlagSpa = (ProductFlagSpa) obj;
        if (Intrinsics.a(this.productFlags, productFlagSpa.productFlags) && Intrinsics.a(this.priceFlags, productFlagSpa.priceFlags)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Component> getPriceFlags() {
        return this.priceFlags;
    }

    @NotNull
    public final List<Component> getProductFlags() {
        return this.productFlags;
    }

    public int hashCode() {
        return this.priceFlags.hashCode() + (this.productFlags.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductFlagSpa(productFlags=");
        sb2.append(this.productFlags);
        sb2.append(", priceFlags=");
        return x.j(sb2, this.priceFlags, ')');
    }
}
