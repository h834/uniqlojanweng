package com.fastretailing.data.account.entity;

import a0.f;
import com.fastretailing.data.uqpay.entity.PayInformation;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewSessionItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class WebViewSessionItem {

    @b("basketId")
    private final String basketId;

    @b("isAuthOptional")
    private final boolean isAuthOptional;

    @b("saveUqPay")
    private final PayInformation payInformation;

    @b("redirectUrl")
    @NotNull
    private final String redirectUrl;

    @b("shouldMergeCart")
    private final boolean shouldMergeCart;

    public WebViewSessionItem(@NotNull String redirectUrl, String str, boolean z10, boolean z11, PayInformation payInformation) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        this.redirectUrl = redirectUrl;
        this.basketId = str;
        this.shouldMergeCart = z10;
        this.isAuthOptional = z11;
        this.payInformation = payInformation;
    }

    public static /* synthetic */ WebViewSessionItem copy$default(WebViewSessionItem webViewSessionItem, String str, String str2, boolean z10, boolean z11, PayInformation payInformation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = webViewSessionItem.redirectUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = webViewSessionItem.basketId;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            z10 = webViewSessionItem.shouldMergeCart;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = webViewSessionItem.isAuthOptional;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            payInformation = webViewSessionItem.payInformation;
        }
        return webViewSessionItem.copy(str, str3, z12, z13, payInformation);
    }

    @NotNull
    public final String component1() {
        return this.redirectUrl;
    }

    public final String component2() {
        return this.basketId;
    }

    public final boolean component3() {
        return this.shouldMergeCart;
    }

    public final boolean component4() {
        return this.isAuthOptional;
    }

    public final PayInformation component5() {
        return this.payInformation;
    }

    @NotNull
    public final WebViewSessionItem copy(@NotNull String redirectUrl, String str, boolean z10, boolean z11, PayInformation payInformation) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        return new WebViewSessionItem(redirectUrl, str, z10, z11, payInformation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewSessionItem)) {
            return false;
        }
        WebViewSessionItem webViewSessionItem = (WebViewSessionItem) obj;
        if (Intrinsics.a(this.redirectUrl, webViewSessionItem.redirectUrl) && Intrinsics.a(this.basketId, webViewSessionItem.basketId) && this.shouldMergeCart == webViewSessionItem.shouldMergeCart && this.isAuthOptional == webViewSessionItem.isAuthOptional && Intrinsics.a(this.payInformation, webViewSessionItem.payInformation)) {
            return true;
        }
        return false;
    }

    public final String getBasketId() {
        return this.basketId;
    }

    public final PayInformation getPayInformation() {
        return this.payInformation;
    }

    @NotNull
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final boolean getShouldMergeCart() {
        return this.shouldMergeCart;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.redirectUrl.hashCode() * 31;
        String str = this.basketId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = f.d(this.isAuthOptional, f.d(this.shouldMergeCart, (hashCode2 + hashCode) * 31, 31), 31);
        PayInformation payInformation = this.payInformation;
        if (payInformation != null) {
            i10 = payInformation.hashCode();
        }
        return d5 + i10;
    }

    public final boolean isAuthOptional() {
        return this.isAuthOptional;
    }

    @NotNull
    public String toString() {
        return "WebViewSessionItem(redirectUrl=" + this.redirectUrl + ", basketId=" + this.basketId + ", shouldMergeCart=" + this.shouldMergeCart + ", isAuthOptional=" + this.isAuthOptional + ", payInformation=" + this.payInformation + ')';
    }

    public /* synthetic */ WebViewSessionItem(String str, String str2, boolean z10, boolean z11, PayInformation payInformation, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? false : z11, payInformation);
    }
}
