package com.fastretailing.data.product.entity;

import b8.c;
import java.io.Serializable;
import java.lang.reflect.Type;
import jh.h;
import jh.k;
import jh.l;
import jh.m;
import kh.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@a(Deserializer.class)
@Metadata
/* loaded from: classes.dex */
public abstract class CmsItem implements Serializable {

    @b("_type")
    @NotNull
    private final LayoutType layoutType;

    /* compiled from: ProductDetailResult.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Deserializer implements l<CmsItem> {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static final h gson = new h();

        /* compiled from: ProductDetailResult.kt */
        @Metadata
        /* loaded from: classes.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // jh.l
        public CmsItem deserialize(m mVar, Type type, k kVar) {
            String a10 = mVar != null ? c.a(mVar.a(), "_type") : null;
            if (a10 != null) {
                switch (a10.hashCode()) {
                    case -1732611901:
                        if (a10.equals("CmsLink")) {
                            return (CmsItem) gson.e(mVar, CmsLinkItem.class);
                        }
                        break;
                    case -949619401:
                        if (a10.equals("CmsImagePlusTextCollection")) {
                            return (CmsItem) gson.e(mVar, CmsImagePlusTextCollectionItem.class);
                        }
                        break;
                    case -720273991:
                        if (a10.equals("CmsImagePlusText")) {
                            return (CmsItem) gson.e(mVar, CmsImagePlusTextItem.class);
                        }
                        break;
                    case -646134076:
                        if (a10.equals("CmsProductCollection")) {
                            return (CmsItem) gson.e(mVar, CmsProductCollectionItem.class);
                        }
                        break;
                    case 1294146713:
                        if (a10.equals("CmsHeading")) {
                            return (CmsItem) gson.e(mVar, CmsHeadingItem.class);
                        }
                        break;
                    case 1635982739:
                        if (a10.equals("CmsTicker")) {
                            return (CmsItem) gson.e(mVar, CmsTickerItem.class);
                        }
                        break;
                }
            }
            return new CmsUnsupportedItem(a10);
        }
    }

    public CmsItem(@NotNull LayoutType layoutType) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.layoutType = layoutType;
    }

    @NotNull
    public LayoutType getLayoutType() {
        return this.layoutType;
    }
}
