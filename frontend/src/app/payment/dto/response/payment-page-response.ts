import { Page } from '../../../pageable/page';
import { PaymentResponse } from './payment-response';
import { PaymentValuesResponse } from './payment-values-response';

export interface PaymentPageResponse {
  paymentResponses: Page<PaymentResponse[]>;
  paymentValuesResponse: PaymentValuesResponse;
}
