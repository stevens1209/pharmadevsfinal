
import { TestBed } from '@angular/core/testing';
import { GuesCheckoutService } from './guest-checkout';



describe('GuesCheckout', () => {
  let service: GuesCheckoutService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(GuesCheckoutService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});






























