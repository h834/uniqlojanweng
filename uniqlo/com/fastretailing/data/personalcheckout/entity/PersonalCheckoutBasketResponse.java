package com.fastretailing.data.personalcheckout.entity;

import a0.a;
import a0.f;
import com.fastretailing.data.common.entity.ErrorResponseForSpa;
import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersonalCheckoutBasketResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class PersonalCheckoutBasketResponse implements SPABFFResponse {

    @b("error")
    private final ErrorResponseForSpa error;

    @b("result")
    @NotNull
    private final PcoBasket result;

    @b("status")
    @NotNull
    private final String status;

    /* compiled from: PersonalCheckoutBasketResponse.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class PcoBasket {

        /* renamed from: id, reason: collision with root package name */
        @b("id")
        @NotNull
        private final String f8000id;

        @b("isTaxCalculated")
        private final boolean isTaxCalculated;

        @b("taxPolicy")
        @NotNull
        private final String taxPolicy;

        public PcoBasket(@NotNull String id2, @NotNull String taxPolicy, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(taxPolicy, "taxPolicy");
            this.f8000id = id2;
            this.taxPolicy = taxPolicy;
            this.isTaxCalculated = z10;
        }

        public static /* synthetic */ PcoBasket copy$default(PcoBasket pcoBasket, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = pcoBasket.f8000id;
            }
            if ((i10 & 2) != 0) {
                str2 = pcoBasket.taxPolicy;
            }
            if ((i10 & 4) != 0) {
                z10 = pcoBasket.isTaxCalculated;
            }
            return pcoBasket.copy(str, str2, z10);
        }

        @NotNull
        public final String component1() {
            return this.f8000id;
        }

        @NotNull
        public final String component2() {
            return this.taxPolicy;
        }

        public final boolean component3() {
            return this.isTaxCalculated;
        }

        @NotNull
        public final PcoBasket copy(@NotNull String id2, @NotNull String taxPolicy, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(taxPolicy, "taxPolicy");
            return new PcoBasket(id2, taxPolicy, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PcoBasket)) {
                return false;
            }
            PcoBasket pcoBasket = (PcoBasket) obj;
            if (Intrinsics.a(this.f8000id, pcoBasket.f8000id) && Intrinsics.a(this.taxPolicy, pcoBasket.taxPolicy) && this.isTaxCalculated == pcoBasket.isTaxCalculated) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getId() {
            return this.f8000id;
        }

        @NotNull
        public final String getTaxPolicy() {
            return this.taxPolicy;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isTaxCalculated) + a.d(this.taxPolicy, this.f8000id.hashCode() * 31, 31);
        }

        public final boolean isTaxCalculated() {
            return this.isTaxCalculated;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PcoBasket(id=");
            sb2.append(this.f8000id);
            sb2.append(", taxPolicy=");
            sb2.append(this.taxPolicy);
            sb2.append(", isTaxCalculated=");
            return f.l(sb2, this.isTaxCalculated, ')');
        }
    }

    public PersonalCheckoutBasketResponse(@NotNull String status, @NotNull PcoBasket result, ErrorResponseForSpa errorResponseForSpa) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
        this.error = errorResponseForSpa;
    }

    public static /* synthetic */ PersonalCheckoutBasketResponse copy$default(PersonalCheckoutBasketResponse personalCheckoutBasketResponse, String str, PcoBasket pcoBasket, ErrorResponseForSpa errorResponseForSpa, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = personalCheckoutBasketResponse.status;
        }
        if ((i10 & 2) != 0) {
            pcoBasket = personalCheckoutBasketResponse.result;
        }
        if ((i10 & 4) != 0) {
            errorResponseForSpa = personalCheckoutBasketResponse.error;
        }
        return personalCheckoutBasketResponse.copy(str, pcoBasket, errorResponseForSpa);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final PcoBasket component2() {
        return this.result;
    }

    public final ErrorResponseForSpa component3() {
        return this.error;
    }

    @NotNull
    public final PersonalCheckoutBasketResponse copy(@NotNull String status, @NotNull PcoBasket result, ErrorResponseForSpa errorResponseForSpa) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new PersonalCheckoutBasketResponse(status, result, errorResponseForSpa);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalCheckoutBasketResponse)) {
            return false;
        }
        PersonalCheckoutBasketResponse personalCheckoutBasketResponse = (PersonalCheckoutBasketResponse) obj;
        if (Intrinsics.a(this.status, personalCheckoutBasketResponse.status) && Intrinsics.a(this.result, personalCheckoutBasketResponse.result) && Intrinsics.a(this.error, personalCheckoutBasketResponse.error)) {
            return true;
        }
        return false;
    }

    public final ErrorResponseForSpa getError() {
        return this.error;
    }

    @NotNull
    public final PcoBasket getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.result.hashCode() + (this.status.hashCode() * 31)) * 31;
        ErrorResponseForSpa errorResponseForSpa = this.error;
        if (errorResponseForSpa == null) {
            hashCode = 0;
        } else {
            hashCode = errorResponseForSpa.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "PersonalCheckoutBasketResponse(status=" + this.status + ", result=" + this.result + ", error=" + this.error + ')';
    }
}
